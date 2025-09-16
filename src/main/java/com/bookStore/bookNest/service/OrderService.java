package com.bookStore.bookNest.service;

import com.bookStore.bookNest.model.*;
import com.bookStore.bookNest.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartService cartService;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;

    public OrderService(OrderRepository orderRepository, CartService cartService,
                        UserRepository userRepository, BookRepository bookRepository){
        this.orderRepository = orderRepository;
        this.cartService = cartService;
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
    }

    // ✅ Place order using userId
    public Order placeOrder(Long userId){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Get cart items using userId
        List<Cart> cartItems = cartService.getCartByUser(userId);

        if(cartItems.isEmpty()) throw new RuntimeException("Cart is empty");

        double total = 0;
        List<OrderItem> orderItems = new ArrayList<>();

        for(Cart c : cartItems){
            Book book = c.getBook();
            int qty = c.getQuantity();

            if(book.getStock() < qty) throw new RuntimeException("Not enough stock: " + book.getTitle());

            double price = book.getPrice() * qty;
            total += price;
            book.setStock(book.getStock() - qty);
            bookRepository.save(book);

            OrderItem item = new OrderItem();
            item.setBook(book);
            item.setQuantity(qty);
            item.setPrice(price);
            orderItems.add(item);
        }

        Order order = new Order();
        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());
        order.setTotalPrice(total);

        for(OrderItem item: orderItems) item.setOrder(order);
        order.setOrderItems(orderItems);

        Order saved = orderRepository.save(order);

        // ✅ Clear cart using userId
        cartService.clearCart(userId);

        return saved;
    }

    // ✅ Get all orders of a user using userId
    public List<Order> getOrdersByUser(Long userId){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return orderRepository.findByUser(user);
    }
}
