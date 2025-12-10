package com.backendourtech.backendourtech.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.backendourtech.backendourtech.Model.User;

public interface UserRepository extends JpaRepository<User, Long> {
	Optional<User> findByEmail(String email);
}
