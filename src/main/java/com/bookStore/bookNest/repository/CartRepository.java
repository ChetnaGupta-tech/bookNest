package com.bookStore.bookNest.repository;

import com.bookStore.bookNest.model.Cart;
import com.bookStore.bookNest.model.User;
import com.bookStore.bookNest.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {
    List<Cart> findByUser(User user);
    Optional<Cart> findByUserAndBook(User user, Book book);
}
