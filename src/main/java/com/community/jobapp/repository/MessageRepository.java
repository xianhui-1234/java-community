package com.community.jobapp.repository;

import com.community.jobapp.model.MessageNotification;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepository extends JpaRepository<MessageNotification, String> {

    List<MessageNotification> findByReceiverIdOrderByCreatedAtDesc(String receiverId);

    List<MessageNotification> findByReceiverIdAndReadIsFalseOrderByCreatedAtDesc(String receiverId);
}
