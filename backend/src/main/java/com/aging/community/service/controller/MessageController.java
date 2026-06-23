package com.aging.community.service.controller;

import com.aging.community.service.dto.Result;
import com.aging.community.service.entity.Message;
import com.aging.community.service.entity.User;
import com.aging.community.service.repository.MessageRepository;
import com.aging.community.service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * 消息管理控制器
 * 负责处理用户间即时消息的收发、联系人列表和未读消息查询请求
 */
@RestController
@RequestMapping("/api/messages")
public class MessageController {

    @Autowired
    private MessageRepository messageRepository;

    @Autowired
    private UserRepository userRepository;

    /**
     * 获取与指定联系人的聊天历史记录
     * @param userId 当前用户ID
     * @param contactId 联系人ID
     * @param page 页码，默认1
     * @param size 每页数量，默认50
     * @return 聊天记录列表及总数，同时自动标记对方消息为已读
     */
    @GetMapping("/history")
    public Result<Map<String, Object>> getHistory(
            @RequestParam Long userId,
            @RequestParam Long contactId,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "50") int size) {

        PageRequest pageRequest = PageRequest.of(page - 1, size, Sort.by(Sort.Direction.ASC, "sendTime"));
        Page<Message> msgPage = messageRepository
                .findBySenderIdAndReceiverIdOrSenderIdAndReceiverIdOrderBySendTimeAsc(
                        userId, contactId, contactId, userId, pageRequest);

        messageRepository.markAsReadBySenderIdAndReceiverId(contactId, userId);

        Map<String, Object> result = new HashMap<>();
        result.put("list", msgPage.getContent());
        result.put("total", msgPage.getTotalElements());
        return Result.success(result);
    }

    /**
     * 获取当前用户的联系人列表
     * @param userId 当前用户ID
     * @return 联系人列表，包含最后一条消息内容、时间和未读数
     */
    @GetMapping("/contacts")
    public Result<List<Map<String, Object>>> getContacts(@RequestParam Long userId) {
        List<Message> lastMessages = messageRepository.findLastMessagesByUserId(userId);

        Set<Long> contactedUserIds = new LinkedHashSet<>();
        for (Message msg : lastMessages) {
            Long otherId = msg.getSenderId().equals(userId) ? msg.getReceiverId() : msg.getSenderId();
            contactedUserIds.add(otherId);
        }

        List<Map<String, Object>> contacts = new ArrayList<>();
        for (Long contactId : contactedUserIds) {
            Optional<User> userOpt = userRepository.findById(contactId);
            if (userOpt.isEmpty()) continue;

            User contact = userOpt.get();

            PageRequest pageReq = PageRequest.of(0, 1, Sort.by(Sort.Direction.DESC, "sendTime"));
            Page<Message> lastMsgPage = messageRepository
                    .findBySenderIdAndReceiverIdOrSenderIdAndReceiverIdOrderBySendTimeAsc(
                            userId, contactId, contactId, userId, pageReq);

            String lastContent = "";
            String lastTime = "";
            if (!lastMsgPage.isEmpty()) {
                Message lastMsg = lastMsgPage.getContent().get(0);
                lastContent = lastMsg.getContent();
                if (lastContent.length() > 30) {
                    lastContent = lastContent.substring(0, 30) + "...";
                }
                lastTime = lastMsg.getSendTime().toString().replace("T", " ").substring(0, 16);
            }

            long unread = messageRepository.countByReceiverIdAndSenderIdAndIsReadFalse(userId, contactId);

            Map<String, Object> contactInfo = new HashMap<>();
            contactInfo.put("userId", contact.getId());
            contactInfo.put("realName", contact.getRealName());
            contactInfo.put("avatar", contact.getAvatar());
            contactInfo.put("role", contact.getRole());
            contactInfo.put("lastContent", lastContent);
            contactInfo.put("lastTime", lastTime);
            contactInfo.put("unread", unread);
            contacts.add(contactInfo);
        }

        contacts.sort((a, b) -> ((String) b.get("lastTime")).compareTo((String) a.get("lastTime")));
        return Result.success(contacts);
    }

    /**
     * 获取当前用户的未读消息总数
     * @param userId 当前用户ID
     * @return 未读消息数
     */
    @GetMapping("/unread")
    public Result<Map<String, Object>> getUnreadCount(@RequestParam Long userId) {
        long count = messageRepository.countByReceiverIdAndIsReadFalse(userId);
        Map<String, Object> result = new HashMap<>();
        result.put("count", count);
        return Result.success(result);
    }

    /**
     * 标记指定联系人的消息为已读
     * @param userId 当前用户ID
     * @param contactId 联系人ID
     * @return 操作结果
     */
    @PutMapping("/read")
    public Result<Void> markAsRead(@RequestParam Long userId, @RequestParam Long contactId) {
        messageRepository.markAsReadBySenderIdAndReceiverId(contactId, userId);
        return Result.success();
    }
}
