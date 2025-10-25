package com.community.jobapp.controller;

import com.community.jobapp.dto.ApiResponse;
import com.community.jobapp.dto.UserRequest;
import com.community.jobapp.model.UserProfile;
import com.community.jobapp.service.UserService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserProfile>> create(@Valid @RequestBody UserRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("created", userService.create(request)));
    }

    @PutMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserProfile>> update(@PathVariable String userId,
                                                           @Valid @RequestBody UserRequest request) {
        return ResponseEntity.ok(ApiResponse.ok(userService.update(userId, request)));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserProfile>> get(@PathVariable String userId) {
        return ResponseEntity.ok(ApiResponse.ok(userService.get(userId)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserProfile>>> list() {
        return ResponseEntity.ok(ApiResponse.ok(userService.list()));
    }
}
