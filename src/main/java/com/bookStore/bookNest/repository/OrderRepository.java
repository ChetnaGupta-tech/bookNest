package com.bookStore.bookNest.repository;

import com.bookStore.bookNest.model.Order;
import com.bookStore.bookNest.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser(User user);
}
