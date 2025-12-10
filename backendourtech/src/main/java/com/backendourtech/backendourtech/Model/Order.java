package com.backendourtech.backendourtech.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(nullable = false, length = 20)
    private String number;

    @Column(nullable = false, length = 255)
    private String email;

    @Column(nullable = false, length = 50)
    private String method;

    @Column(nullable = false, length = 500)
    private String address;

    @Column(nullable = false, length = 1000)
    private String totalProducts;

    @Column(nullable = false)
    private Double totalPrice;

    // Constructeurs
    public Order() {}

    public Order(Long userId, String name, String number, String email, String method, String address, String totalProducts, Double totalPrice) {
        this.userId = userId;
        this.name = name;
        this.number = number;
        this.email = email;
        this.method = method;
        this.address = address;
        this.totalProducts = totalProducts;
        this.totalPrice = totalPrice;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getTotalProducts() { return totalProducts; }
    public void setTotalProducts(String totalProducts) { this.totalProducts = totalProducts; }
    public Double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(Double totalPrice) { this.totalPrice = totalPrice; }
}
