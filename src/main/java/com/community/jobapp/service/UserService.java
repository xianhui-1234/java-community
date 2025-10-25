package com.community.jobapp.service;

import com.community.jobapp.dto.UserRequest;
import com.community.jobapp.exception.ResourceNotFoundException;
import com.community.jobapp.model.UserProfile;
import com.community.jobapp.repository.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserProfile create(UserRequest request) {
        UserProfile profile = new UserProfile();
        apply(profile, request);
        return userRepository.save(profile);
    }

    public UserProfile update(String id, UserRequest request) {
        UserProfile profile = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
        apply(profile, request);
        return userRepository.save(profile);
    }

    public UserProfile get(String id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
    }

    public List<UserProfile> list() {
        return userRepository.findAll();
    }

    private void apply(UserProfile profile, UserRequest request) {
        profile.setNickname(request.getNickname());
        profile.setPhone(request.getPhone());
        profile.setCity(request.getCity());
        profile.setVerified(request.isVerified());
        profile.setPremiumMember(request.isPremiumMember());
    }
}
