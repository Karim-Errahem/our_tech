package com.backendourtech.backendourtech.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backendourtech.backendourtech.Model.Cart;
import com.backendourtech.backendourtech.Repository.CartRepository;


@RestController
@RequestMapping("/api/cart")
public class CartController {
	private final CartRepository repo;
	public CartController(CartRepository repo){ this.repo = repo; }

	@PostMapping
	public ResponseEntity<?> add(@RequestBody Map<String,Object> body){
		Number userIdN = (Number)((Map)body.get("user")).get("id");
		Number productIdN = (Number)((Map)body.get("product")).get("id");
		String name = (String) body.get("name");
		Number priceN = (Number) body.get("price");
		Number qtyN = (Number) body.get("quantity");
		String image = (String) body.getOrDefault("image", null);

		Cart c = new Cart();
		c.setUserId(userIdN.longValue());
		c.setProductId(productIdN.longValue());
		c.setName(name);
		c.setPrice(priceN.doubleValue());
		c.setQuantity(qtyN != null ? qtyN.intValue() : 1);
		c.setImage(image);
		try {
			repo.save(c);
		} catch (Exception e) {
			return ResponseEntity.status(500).body("Error saving cart: " + e.getMessage());
		}
		return ResponseEntity.ok(c);
	}

	@GetMapping("/user/{userId}")
	public List<Cart> byUser(@PathVariable Long userId){
		return repo.findByUserId(userId);
	}

	@DeleteMapping("/user/{userId}")
	@Transactional
	public ResponseEntity<?> clearUser(@PathVariable Long userId){
		repo.deleteByUserId(userId);
		return ResponseEntity.noContent().build();
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> delete(@PathVariable Long id){
		repo.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}
