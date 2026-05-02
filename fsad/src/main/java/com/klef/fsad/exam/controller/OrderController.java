package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.Order;
import com.klef.fsad.exam.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService service;

    // POST → Add Order
    @PostMapping("/add")
    public Order addOrder(@RequestBody Order order) {
        return service.addOrder(order);
    }

    // GET → Fetch All Orders
    @GetMapping("/all")
    public List<Order> getOrders() {
        return service.getAllOrders();
    }
}