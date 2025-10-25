package com.community.jobapp.repository;

import com.community.jobapp.model.Job;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, String> {

    List<Job> findByCityIgnoreCase(String city);
}
