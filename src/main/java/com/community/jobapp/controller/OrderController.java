package com.community.jobapp.controller;

import com.community.jobapp.dto.ApiResponse;
import com.community.jobapp.dto.OrderRequest;
import com.community.jobapp.model.Order;
import com.community.jobapp.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Order>> createOrder(@Valid @RequestBody OrderRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("created", orderService.createOrder(request)));
    }

    @PostMapping("/{orderId}/status")
    public ResponseEntity<ApiResponse<Order>> updateStatus(@PathVariable String orderId,
                                                           @RequestParam Order.OrderStatus status) {
        return ResponseEntity.ok(ApiResponse.ok(orderService.transitionStatus(orderId, status)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Order>>> listOrders(@RequestParam(required = false) String takerId,
                                                               @RequestParam(required = false) String publisherId) {
        if (takerId != null) {
            return ResponseEntity.ok(ApiResponse.ok(orderService.listByTaker(takerId)));
        }
        if (publisherId != null) {
            return ResponseEntity.ok(ApiResponse.ok(orderService.listByPublisher(publisherId)));
        }
        return ResponseEntity.ok(ApiResponse.ok(orderService.listOrders()));
    }
}
