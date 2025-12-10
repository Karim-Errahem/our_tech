package com.backendourtech.backendourtech.Controller;

import java.util.Map;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backendourtech.backendourtech.Model.User;
import com.backendourtech.backendourtech.Repository.UserRepository;


@RestController
@RequestMapping("/api/users")
public class UserController {
	private final UserRepository userRepo;
	private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

	public UserController(UserRepository userRepo) { this.userRepo = userRepo; }

	@PostMapping
	public ResponseEntity<?> register(@RequestBody Map<String,String> body){
		String name = body.get("name");
		String email = body.get("email");
		String password = body.get("password");
		if(name == null || name.trim().isEmpty() || email == null || email.trim().isEmpty() || password == null || password.trim().isEmpty()) return ResponseEntity.badRequest().body("Missing fields");
		email = email.trim().toLowerCase();
		if(userRepo.findByEmail(email).isPresent()) return ResponseEntity.status(409).body("Email exists");
		User u = new User(name.trim(), email, encoder.encode(password.trim()));
		try {
			userRepo.save(u);
		} catch (Exception e) {
			return ResponseEntity.status(500).body("Error saving user: " + e.getMessage());
		}
		return ResponseEntity.ok(Map.of("id", u.getId(), "name", u.getName(), "email", u.getEmail()));
	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody Map<String,String> body){
		String email = body.get("email");
		String password = body.get("password");
		if(email == null || email.trim().isEmpty() || password == null || password.trim().isEmpty()) return ResponseEntity.badRequest().body("Missing fields");
		email = email.trim().toLowerCase();
		Optional<User> opt = userRepo.findByEmail(email);
		if(opt.isEmpty()) return ResponseEntity.status(401).body("Invalid credentials");
		User u = opt.get();
		if(!encoder.matches(password.trim(), u.getPassword())) return ResponseEntity.status(401).body("Invalid credentials");
		return ResponseEntity.ok(Map.of("id", u.getId(), "name", u.getName(), "email", u.getEmail()));
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> getUser(@PathVariable Long id) {
		Optional<User> opt = userRepo.findById(id);
		if (opt.isEmpty()) return ResponseEntity.notFound().build();
		User u = opt.get();
		return ResponseEntity.ok(Map.of("id", u.getId(), "name", u.getName(), "email", u.getEmail()));
	}
}
