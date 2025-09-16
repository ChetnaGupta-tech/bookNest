package com.bookStore.bookNest.repository;

import com.bookStore.bookNest.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {}
