package com.backendourtech.backendourtech.Controller;

import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.backendourtech.backendourtech.Model.Product;
import com.backendourtech.backendourtech.Repository.ProductRepository;
import com.fasterxml.jackson.databind.ObjectMapper;


 // allow frontend requests during development
@RestController
@RequestMapping("/api/products")
public class ProductController {
	// Insert: logger + object mapper
	private static final Logger logger = LoggerFactory.getLogger(ProductController.class);
	private final ObjectMapper mapper = new ObjectMapper();

	// Insert: in-memory bounded log buffer
	private static final ConcurrentLinkedQueue<String> LOG_BUFFER = new ConcurrentLinkedQueue<>();
	private static final int MAX_LOG_ENTRIES = 200;
	private static void appendLog(String s) {
		LOG_BUFFER.add("[" + Instant.now().toString() + "] " + s);
		while (LOG_BUFFER.size() > MAX_LOG_ENTRIES) {
			LOG_BUFFER.poll();
		}
	}

	// NEW: allow other controllers to append into the same in-memory buffer
	public static void addLog(String s) {
		appendLog(s);
	}

	private final ProductRepository repo;
	public ProductController(ProductRepository repo){ this.repo = repo; }

	// Helper: produce a JSON-friendly DTO map that includes computed imagePreview and images
	private Map<String,Object> toDto(Product p){
		Map<String,Object> m = new HashMap<>();
		m.put("id", p.getId());
		m.put("name", p.getName());
		m.put("details", p.getDetails());
		m.put("price", p.getPrice());

		// keep both camelCase and snake_case image fields for compatibility
		String img = p.getImage();
		String img1 = p.getImage1();
		String img2 = p.getImage2();
		String img3 = p.getImage3();

		m.put("image", img);
		m.put("image1", img1);
		m.put("image2", img2);
		m.put("image3", img3);
		// snake_case aliases
		m.put("image_1", img1);
		m.put("image_2", img2);
		m.put("image_3", img3);

		// compute imagePreview: prefer image then image1..image3
		String preview = (img != null && !img.isBlank()) ? img :
			(img1 != null && !img1.isBlank()) ? img1 :
			(img2 != null && !img2.isBlank()) ? img2 :
			(img3 != null && !img3.isBlank()) ? img3 : "";
		m.put("imagePreview", preview);

		// images list: always 4 entries in fixed positions [image, image1, image2, image3]
		List<String> imgs = new ArrayList<>();
		imgs.add(img == null ? "" : img);
		imgs.add(img1 == null ? "" : img1);
		imgs.add(img2 == null ? "" : img2);
		imgs.add(img3 == null ? "" : img3);
		m.put("images", imgs);

		return m;
	}

	// Helper to create a log-friendly (truncated) copy of DTOs to avoid huge base64 in logs
	private Object makeLogFriendly(Object value) {
		if (value == null) return null;
		if (value instanceof String) {
			String s = (String) value;
			if (s.isBlank()) return "";
			// If data URI or long base64, show a short preview and an indicator
			String trimmed = s.trim();
			if (trimmed.startsWith("data:")) {
				int show = Math.min(120, trimmed.length());
				return trimmed.substring(0, show) + (trimmed.length() > show ? "...(dataURI,truncated)" : "");
			}
			// normal long string truncation
			if (trimmed.length() > 200) return trimmed.substring(0, 200) + "...(truncated)";
			return trimmed;
		}
		if (value instanceof Map) {
			@SuppressWarnings("unchecked")
			Map<String, Object> m = (Map<String, Object>) value;
			Map<String, Object> out = new HashMap<>();
			for (Map.Entry<String, Object> e : m.entrySet()) {
				out.put(e.getKey(), makeLogFriendly(e.getValue()));
			}
			return out;
		}
		if (value instanceof List) {
			@SuppressWarnings("unchecked")
			List<Object> l = (List<Object>) value;
			List<Object> out = new ArrayList<>();
			for (Object o : l) out.add(makeLogFriendly(o));
			return out;
		}
		// fallback
		return value.toString();
	}

	@GetMapping
	public List<Map<String,Object>> all(){
		List<Product> list = repo.findAll();
		// seed minimal data if empty (dev convenience)
		if(list.isEmpty()){
			repo.save(new Product("Gaming Headphone", 199.0, "/gaming_headphone.png", "3D model available"));
			list = repo.findAll();
		}

		// map to DTOs
		List<Map<String,Object>> dtoList = list.stream().map(this::toDto).collect(Collectors.toList());

		// Insert: backend logging of response (use log-friendly copy)
		try {
			String summary = String.format("GET /api/products - returning %d products", dtoList.size());
			logger.info(summary);
			appendLog(summary);

			if (logger.isDebugEnabled()) {
				Object friendly = makeLogFriendly(dtoList);
				String json = mapper.writeValueAsString(friendly);
				logger.debug("GET /api/products response JSON (truncated for logs): {}", json);
				appendLog("DEBUG JSON: " + (json.length() > 2000 ? json.substring(0, 2000) + "...(truncated)" : json));
			}
		} catch (Exception e) {
			logger.warn("Failed to serialize products for logging", e);
			appendLog("WARN: Failed to serialize products for logging: " + e.getMessage());
		}

		return dtoList;
	}

	@GetMapping("/search")
	public List<Map<String,Object>> search(@RequestParam(name="name", required=false, defaultValue="") String name){
		List<Product> result;
		if(name.isBlank()) result = repo.findAll();
		else result = repo.findByNameContainingIgnoreCase(name);

		// map to DTOs
		List<Map<String,Object>> dtoList = result.stream().map(this::toDto).collect(Collectors.toList());

		// Insert: backend logging for search (use log-friendly copy)
		try {
			String summary = String.format("GET /api/products/search name='%s' - returning %d products", name, dtoList.size());
			logger.info(summary);
			appendLog(summary);

			if (logger.isDebugEnabled()) {
				Object friendly = makeLogFriendly(dtoList);
				String json = mapper.writeValueAsString(friendly);
				logger.debug("GET /api/products/search response JSON (truncated for logs): {}", json);
				appendLog("DEBUG JSON: " + (json.length() > 2000 ? json.substring(0, 2000) + "...(truncated)" : json));
			}
		} catch (Exception e) {
			logger.warn("Failed to serialize search results for logging", e);
			appendLog("WARN: Failed to serialize search results for logging: " + e.getMessage());
		}

		return dtoList;
	}

	// New: return a snapshot of the server log buffer for other controllers
	public static List<String> getLogSnapshot() {
		return new ArrayList<>(LOG_BUFFER);
	}

	// New: expose recent server logs to the frontend (returns array of log lines)
	@GetMapping("/logs")
	public List<String> logs() {
		return new ArrayList<>(LOG_BUFFER);
	}
}
