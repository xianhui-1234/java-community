package com.community.jobapp.repository;

import com.community.jobapp.model.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserProfile, String> {
}
