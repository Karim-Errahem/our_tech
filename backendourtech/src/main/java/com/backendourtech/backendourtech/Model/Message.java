package com.backendourtech.backendourtech.Model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "messages")
public class Message {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private Long userId;
	private String name;
	private String email;
	private String number;
	@Column(length = 4000)
	private String message;
	private LocalDateTime createdAt = LocalDateTime.now();

	// Constructeurs
	public Message() {}

	public Message(Long id, Long userId, String name, String email, String number, String message, LocalDateTime createdAt) {
		this.id = id;
		this.userId = userId;
		this.name = name;
		this.email = email;
		this.number = number;
		this.message = message;
		this.createdAt = createdAt;
	}

	// Getters et Setters
	public Long getId(){ return id; }
	public void setId(Long id){ this.id = id; }
	public Long getUserId(){ return userId; }
	public void setUserId(Long userId){ this.userId = userId; }
	public String getName(){ return name; }
	public void setName(String name){ this.name = name; }
	public String getEmail(){ return email; }
	public void setEmail(String email){ this.email = email; }
	public String getNumber(){ return number; }
	public void setNumber(String number){ this.number = number; }
	public String getMessage(){ return message; }
	public void setMessage(String message){ this.message = message; }
	public LocalDateTime getCreatedAt(){ return createdAt; }
	public void setCreatedAt(LocalDateTime createdAt){ this.createdAt = createdAt; }
}
