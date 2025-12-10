package com.backendourtech.backendourtech.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class LogsController {

	@GetMapping("/logs")
	public List<String> logs() {
		// reuse ProductController's in-memory buffer snapshot
		return ProductController.getLogSnapshot();
	}
}