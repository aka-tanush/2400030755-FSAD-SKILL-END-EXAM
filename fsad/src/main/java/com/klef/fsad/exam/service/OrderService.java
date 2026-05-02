package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Order;
import com.klef.fsad.exam.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repository;

    public Order addOrder(Order order) {
        if (order.getOrderId() == null) {
            throw new RuntimeException("Order ID must not be null");
        }
        return repository.save(order);
    }

    public List<Order> getAllOrders() {
        return repository.findAll();
    }
}