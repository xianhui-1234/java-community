package com.community.jobapp.repository;

import com.community.jobapp.model.DiscussionPost;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<DiscussionPost, String> {

    List<DiscussionPost> findByCityIgnoreCase(String city);

    List<DiscussionPost> findByCategory(String category);
}
