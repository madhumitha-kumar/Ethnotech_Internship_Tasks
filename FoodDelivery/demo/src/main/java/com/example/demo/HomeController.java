package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class HomeController {

    private final OrderRepository orderRepository;

    // Constructor Injection
    public HomeController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @PostMapping("/order")
    public Order createOrder(@RequestParam int qty) {

        int price = 200;
        int total = price * qty;

        Order order = new Order(qty, price, total);
        return orderRepository.save(order);
    }

    @GetMapping("/orders")
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}