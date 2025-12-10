package com.backendourtech.backendourtech.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backendourtech.backendourtech.Model.Wishlist;
import com.backendourtech.backendourtech.Repository.WishlistRepository;


@RestController
@RequestMapping("/api/wishlist")
public class WishlistController {
	private final WishlistRepository repo;
	public WishlistController(WishlistRepository repo){ this.repo = repo; }

	@PostMapping
	public ResponseEntity<?> add(@RequestBody Map<String,Object> body){
		Number userIdN = (Number)((Map)body.get("user")).get("id");
		Number productIdN = (Number)((Map)body.get("product")).get("id");
		String name = (String) body.get("name");
		Number priceN = (Number) body.get("price");
		String image = (String) body.getOrDefault("image", null);

		Wishlist w = new Wishlist();
		w.setUserId(userIdN.longValue());
		w.setProductId(productIdN.longValue());
		w.setName(name);
		w.setPrice(priceN.doubleValue());
		w.setImage(image);
		repo.save(w);
		return ResponseEntity.ok(w);
	}

	@GetMapping("/user/{userId}")
	public List<Wishlist> byUser(@PathVariable Long userId){
		return repo.findByUserId(userId);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> remove(@PathVariable Long id){
		repo.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}
