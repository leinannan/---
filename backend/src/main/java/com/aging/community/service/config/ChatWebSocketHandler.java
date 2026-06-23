package com.aging.community.service.config;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.aging.community.service.entity.Message;
import com.aging.community.service.repository.MessageRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.*;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class ChatWebSocketHandler extends TextWebSocketHandler {

    private static final Logger log = LoggerFactory.getLogger(ChatWebSocketHandler.class);
    private static final ObjectMapper objectMapper = new ObjectMapper();

    private static final Map<Long, WebSocketSession> onlineSessions = new ConcurrentHashMap<>();

    @Autowired
    private MessageRepository messageRepository;

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        Long userId = extractUserId(session);
        if (userId == null) {
            session.close(CloseStatus.BAD_DATA);
            return;
        }
        onlineSessions.put(userId, session);
        log.info("用户 {} 已连接 WebSocket", userId);
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        Long userId = extractUserId(session);
        if (userId != null) {
            onlineSessions.remove(userId);
            log.info("用户 {} 已断开 WebSocket", userId);
        }
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage textMessage) throws Exception {
        Long userId = extractUserId(session);
        if (userId == null) return;

        try {
            JsonNode node = objectMapper.readTree(textMessage.getPayload());
            String type = node.has("type") ? node.get("type").asText() : "CHAT";

            if ("CHAT".equals(type)) {
                handleChatMessage(userId, node, session);
            } else if ("READ".equals(type)) {
                handleReadReceipt(userId, node);
            }
        } catch (Exception e) {
            log.error("处理 WebSocket 消息失败", e);
        }
    }

    private void handleChatMessage(Long userId, JsonNode node, WebSocketSession session) throws Exception {
        Long toUserId = node.get("toUserId").asLong();
        String content = node.get("content").asText();

        Message msg = new Message();
        msg.setSenderId(userId);
        msg.setReceiverId(toUserId);
        msg.setContent(content);
        messageRepository.save(msg);

        String json = objectMapper.writeValueAsString(Map.of(
                "type", "CHAT",
                "id", msg.getId(),
                "senderId", userId,
                "receiverId", toUserId,
                "content", content,
                "sendTime", msg.getSendTime().toString()
        ));

        WebSocketSession targetSession = onlineSessions.get(toUserId);
        if (targetSession != null && targetSession.isOpen()) {
            targetSession.sendMessage(new TextMessage(json));
        }

        session.sendMessage(new TextMessage(json));
    }

    private void handleReadReceipt(Long userId, JsonNode node) throws Exception {
        Long fromUserId = node.get("fromUserId").asLong();
        messageRepository.markAsReadBySenderIdAndReceiverId(fromUserId, userId);

        WebSocketSession fromSession = onlineSessions.get(fromUserId);
        if (fromSession != null && fromSession.isOpen()) {
            String notify = objectMapper.writeValueAsString(Map.of(
                    "type", "READ",
                    "fromUserId", userId,
                    "toUserId", fromUserId
            ));
            fromSession.sendMessage(new TextMessage(notify));
        }
    }

    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
        Long userId = extractUserId(session);
        log.error("WebSocket 错误, 用户: {}", userId, exception);
        if (session.isOpen()) {
            session.close(CloseStatus.SERVER_ERROR);
        }
    }

    private Long extractUserId(WebSocketSession session) {
        try {
            String path = session.getUri().getPath();
            String[] parts = path.split("/");
            return Long.parseLong(parts[parts.length - 1]);
        } catch (Exception e) {
            log.error("解析 userId 失败", e);
            return null;
        }
    }

    public static boolean isUserOnline(Long userId) {
        WebSocketSession session = onlineSessions.get(userId);
        return session != null && session.isOpen();
    }
}
