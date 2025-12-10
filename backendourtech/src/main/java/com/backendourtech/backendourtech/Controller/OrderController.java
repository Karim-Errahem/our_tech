package com.backendourtech.backendourtech.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backendourtech.backendourtech.Model.Order;
import com.backendourtech.backendourtech.Repository.OrderRepository;


@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderRepository repo;

    public OrderController(OrderRepository repo) { this.repo = repo; }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Map<String, Object> body) {
        try {
            Number userIdN = (Number) ((Map) body.get("user")).get("id");
            String name = (String) body.get("name");
            String number = (String) body.get("number");
            String email = (String) body.get("email");
            String method = (String) body.get("method");
            String address = (String) body.get("address");
            String totalProducts = (String) body.get("totalProducts");
            Number totalPriceN = (Number) body.get("totalPrice");

            Order order = new Order(
                userIdN.longValue(),
                name,
                number,
                email,
                method,
                address,
                totalProducts,
                totalPriceN.doubleValue()
            );
            repo.save(order);
            return ResponseEntity.ok(order);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error creating order: " + e.getMessage());
        }
    }

    @GetMapping("/user/{userId}")
    public List<Order> getByUser(@PathVariable Long userId) {
        return repo.findByUserId(userId);
    }
}
