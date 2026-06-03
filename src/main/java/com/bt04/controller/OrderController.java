package com.bt04.controller;

import com.bt04.model.dto.OrderRequest;
import com.bt04.model.dto.UpdateStatusRequest;
import com.bt04.model.entity.Order;
import com.bt04.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // Chỉ CUSTOMER đặt hàng
    @PreAuthorize("hasRole('CUSTOMER')")
    @PostMapping
    public Order createOrder(Authentication auth, @RequestBody OrderRequest request) {
        return orderService.createOrder(auth.getName(), request);
    }

    // Chỉ CUSTOMER xem lịch sử đơn của mình
    @PreAuthorize("hasRole('CUSTOMER')")
    @GetMapping("/my")
    public List<Order> getMyOrders(Authentication auth) {
        return orderService.getMyOrders(auth.getName());
    }

    // STAFF và ADMIN xem tất cả đơn
    @PreAuthorize("hasAnyRole('STAFF', 'ADMIN')")
    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    // Chỉ STAFF cập nhật trạng thái
    @PreAuthorize("hasRole('STAFF')")
    @PutMapping("/{id}/status")
    public Order updateStatus(@PathVariable Long id, @RequestBody UpdateStatusRequest request) {
        return orderService.updateStatus(id, request.getStatus());
    }
}