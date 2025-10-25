package com.community.jobapp.service;

import com.community.jobapp.dto.PostRequest;
import com.community.jobapp.exception.ResourceNotFoundException;
import com.community.jobapp.model.DiscussionPost;
import com.community.jobapp.repository.PostRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.Instant;
import java.util.Collections;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final ObjectMapper objectMapper;

    public PostService(PostRepository postRepository, ObjectMapper objectMapper) {
        this.postRepository = postRepository;
        this.objectMapper = objectMapper;
    }

    public DiscussionPost create(PostRequest request) {
        DiscussionPost post = new DiscussionPost();
        post.setAuthorId(request.getAuthorId());
        post.setAuthorNickname(request.getAuthorNickname());
        post.setCity(request.getCity());
        post.setCategory(request.getCategory());
        post.setContent(request.getContent());
        post.setCreatedAt(Instant.now());
        post.setImagesJson(writeImages(request.getImages()));
        return postRepository.save(post);
    }

    public DiscussionPost like(String postId) {
        DiscussionPost post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found: " + postId));
        post.setLikes(post.getLikes() + 1);
        return postRepository.save(post);
    }

    public List<DiscussionPost> listAll() {
        return postRepository.findAll();
    }

    public List<DiscussionPost> listByCity(String city) {
        return postRepository.findByCityIgnoreCase(city);
    }

    private String writeImages(List<String> images) {
        if (images == null || images.isEmpty()) {
            return "[]";
        }
        try {
            return objectMapper.writeValueAsString(images);
        } catch (JsonProcessingException e) {
            return "[]";
        }
    }
}
