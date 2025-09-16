package com.bookStore.bookNest.controller;

import com.bookStore.bookNest.model.Order;
import com.bookStore.bookNest.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService){
        this.orderService = orderService;
    }

    // ✅ Place order (userId ke liye cart se order bana dega)
    @PostMapping("/place/{userId}")
    public Order placeOrder(@PathVariable Long userId){
        return orderService.placeOrder(userId);
    }

    // ✅ Get all orders for a user
    @GetMapping("/user/{userId}")
    public List<Order> getOrdersByUser(@PathVariable Long userId){
        return orderService.getOrdersByUser(userId);
    }
}
