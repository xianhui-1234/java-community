package com.community.jobapp.service;

import com.community.jobapp.dto.OrderRequest;
import com.community.jobapp.exception.ResourceNotFoundException;
import com.community.jobapp.model.Job;
import com.community.jobapp.model.Order;
import com.community.jobapp.repository.JobRepository;
import com.community.jobapp.repository.OrderRepository;
import java.time.Instant;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final JobRepository jobRepository;

    public OrderService(OrderRepository orderRepository, JobRepository jobRepository) {
        this.orderRepository = orderRepository;
        this.jobRepository = jobRepository;
    }

    public Order createOrder(OrderRequest request) {
        Job job = jobRepository.findById(request.getJobId())
                .orElseThrow(() -> new ResourceNotFoundException("Job not found: " + request.getJobId()));

        Order order = new Order();
        order.setJobId(request.getJobId());
        order.setPublisherId(request.getPublisherId());
        order.setTakerId(request.getTakerId());
        order.setAmount(request.getAmount());
        order.setEscrowed(request.isEscrowed());

        if (request.isEscrowed()) {
            order.setStatus(Order.OrderStatus.ESCROWED);
            job.setStatus(Job.JobStatus.RESERVED);
            jobRepository.save(job);
        }

        return orderRepository.save(order);
    }

    public Order transitionStatus(String orderId, Order.OrderStatus status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found: " + orderId));
        order.setStatus(status);
        if (status == Order.OrderStatus.IN_PROGRESS) {
            order.setAcceptedAt(Instant.now());
        } else if (status == Order.OrderStatus.COMPLETED) {
            order.setCompletedAt(Instant.now());
            jobRepository.findById(order.getJobId()).ifPresent(job -> {
                job.setStatus(Job.JobStatus.COMPLETED);
                jobRepository.save(job);
            });
        }
        return orderRepository.save(order);
    }

    public List<Order> listOrders() {
        return orderRepository.findAll();
    }

    public List<Order> listByTaker(String takerId) {
        return orderRepository.findByTakerId(takerId);
    }

    public List<Order> listByPublisher(String publisherId) {
        return orderRepository.findByPublisherId(publisherId);
    }
}
