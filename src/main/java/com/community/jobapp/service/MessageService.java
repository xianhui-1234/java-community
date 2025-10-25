package com.community.jobapp.service;

import com.community.jobapp.dto.MessageRequest;
import com.community.jobapp.model.MessageNotification;
import com.community.jobapp.repository.MessageRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class MessageService {

    private final MessageRepository messageRepository;

    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public MessageNotification create(MessageRequest request) {
        MessageNotification message = new MessageNotification();
        message.setSenderId(request.getSenderId());
        message.setReceiverId(request.getReceiverId());
        message.setType(request.getType());
        message.setContent(request.getContent());
        message.setRead(false);
        return messageRepository.save(message);
    }

    public List<MessageNotification> listByReceiver(String receiverId) {
        return messageRepository.findByReceiverIdOrderByCreatedAtDesc(receiverId);
    }

    public List<MessageNotification> listUnread(String receiverId) {
        return messageRepository.findByReceiverIdAndReadIsFalseOrderByCreatedAtDesc(receiverId);
    }
}
