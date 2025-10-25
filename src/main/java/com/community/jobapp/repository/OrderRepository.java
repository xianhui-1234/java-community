package com.community.jobapp.repository;

import com.community.jobapp.model.Order;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, String> {

    List<Order> findByJobId(String jobId);

    List<Order> findByTakerId(String takerId);

    List<Order> findByPublisherId(String publisherId);
}
