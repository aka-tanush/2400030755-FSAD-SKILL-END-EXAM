package com.klef.fsad.exam.repository;

import com.klef.fsad.exam.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}