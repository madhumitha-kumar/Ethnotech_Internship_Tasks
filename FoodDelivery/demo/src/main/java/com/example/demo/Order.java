package com.example.demo;

import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int quantity;
    private int price;
    private int total;

    public Order() {}

    public Order(int quantity, int price, int total) {
        this.quantity = quantity;
        this.price = price;
        this.total = total;
    }

    public Long getId() { return id; }
    public int getQuantity() { return quantity; }
    public int getPrice() { return price; }
    public int getTotal() { return total; }

    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setPrice(int price) { this.price = price; }
    public void setTotal(int total) { this.total = total; }
}