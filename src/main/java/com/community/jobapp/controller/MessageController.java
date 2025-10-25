package com.community.jobapp.controller;

import com.community.jobapp.dto.ApiResponse;
import com.community.jobapp.dto.MessageRequest;
import com.community.jobapp.model.MessageNotification;
import com.community.jobapp.service.MessageService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<MessageNotification>> create(@Valid @RequestBody MessageRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("created", messageService.create(request)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<MessageNotification>>> list(
            @RequestParam String receiverId,
            @RequestParam(required = false) boolean unread
    ) {
        if (unread) {
            return ResponseEntity.ok(ApiResponse.ok(messageService.listUnread(receiverId)));
        }
        return ResponseEntity.ok(ApiResponse.ok(messageService.listByReceiver(receiverId)));
    }
}
