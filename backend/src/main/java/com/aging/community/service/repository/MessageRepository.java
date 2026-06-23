package com.aging.community.service.repository;

import com.aging.community.service.entity.Message;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {

    Page<Message> findBySenderIdAndReceiverIdOrSenderIdAndReceiverIdOrderBySendTimeAsc(
            Long senderA, Long receiverB, Long senderB, Long receiverA, Pageable pageable);

    long countByReceiverIdAndIsReadFalse(Long receiverId);

    long countByReceiverIdAndSenderIdAndIsReadFalse(Long receiverId, Long senderId);

    List<Message> findByReceiverIdAndIsReadFalse(Long receiverId);

    @Modifying
    @Transactional
    @Query("UPDATE Message m SET m.isRead = true " +
            "WHERE m.senderId = :senderId AND m.receiverId = :receiverId AND m.isRead = false")
    void markAsReadBySenderIdAndReceiverId(@Param("senderId") Long senderId,
                                           @Param("receiverId") Long receiverId);

    @Query("SELECT m FROM Message m WHERE (m.senderId = :userId OR m.receiverId = :userId) " +
            "AND m.id IN (SELECT MAX(m2.id) FROM Message m2 " +
            "WHERE m2.senderId = :userId OR m2.receiverId = :userId " +
            "GROUP BY CASE WHEN m2.senderId < m2.receiverId THEN m2.senderId ELSE m2.receiverId END, " +
            "CASE WHEN m2.senderId < m2.receiverId THEN m2.receiverId ELSE m2.senderId END)")
    List<Message> findLastMessagesByUserId(@Param("userId") Long userId);
}
