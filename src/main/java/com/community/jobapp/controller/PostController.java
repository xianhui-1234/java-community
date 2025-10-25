package com.community.jobapp.controller;

import com.community.jobapp.dto.ApiResponse;
import com.community.jobapp.dto.PostRequest;
import com.community.jobapp.model.DiscussionPost;
import com.community.jobapp.service.PostService;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Valid;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;
    private final ObjectMapper objectMapper;

    private static final TypeReference<List<String>> LIST_STRING = new TypeReference<>() {
    };

    public PostController(PostService postService, ObjectMapper objectMapper) {
        this.postService = postService;
        this.objectMapper = objectMapper;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Map<String, Object>>> create(@Valid @RequestBody PostRequest request) {
        DiscussionPost post = postService.create(request);
        return ResponseEntity.ok(ApiResponse.ok("created", toPayload(post)));
    }

    @PostMapping("/{postId}/like")
    public ResponseEntity<ApiResponse<Map<String, Object>>> like(@PathVariable String postId) {
        DiscussionPost post = postService.like(postId);
        return ResponseEntity.ok(ApiResponse.ok(toPayload(post)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> list(@RequestParam(required = false) String city) {
        List<DiscussionPost> posts = (city != null && !city.isBlank())
                ? postService.listByCity(city)
                : postService.listAll();
        return ResponseEntity.ok(ApiResponse.ok(posts.stream().map(this::toPayload).toList()));
    }

    private Map<String, Object> toPayload(DiscussionPost post) {
        return Map.of(
                "id", post.getId(),
                "authorId", post.getAuthorId(),
                "authorNickname", post.getAuthorNickname(),
                "city", post.getCity(),
                "category", post.getCategory(),
                "content", post.getContent(),
                "images", readImages(post.getImagesJson()),
                "likes", post.getLikes(),
                "favorites", post.getFavorites(),
                "comments", post.getComments(),
                "createdAt", post.getCreatedAt()
        );
    }

    private List<String> readImages(String imagesJson) {
        if (imagesJson == null || imagesJson.isBlank()) {
            return Collections.emptyList();
        }
        try {
            return objectMapper.readValue(imagesJson, LIST_STRING);
        } catch (Exception ex) {
            return Collections.emptyList();
        }
    }
}
