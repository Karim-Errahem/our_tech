package com.backendourtech.backendourtech.Model;

import java.util.Arrays;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "products")
public class Product {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, length = 255)
	private String name;

	@Column(length = 1000)
	private String details;

	@Column(nullable = false)
	private Double price;

	@Column(name = "image_01", length = 500)
	private String image1;

	@Column(name = "image_02", length = 500)
	private String image2;

	@Column(name = "image_03", length = 500)
	private String image3;

	@Column(name = "image", length = 500)
	private String image;

	// Constructeurs
	public Product() {}

	public Product(String name, Double price, String image, String details){
		this.name = name; this.price = price; this.image = image; this.details = details;
	}

	// Getters et Setters
	public Long getId(){ return id; }
	public void setId(Long id){ this.id = id; }
	public String getName(){ return name; }
	public void setName(String name){ this.name = name; }
	public String getDetails(){ return details; }
	public void setDetails(String details){ this.details = details; }
	public Double getPrice(){ return price; }
	public void setPrice(Double price){ this.price = price; }

	// Ensure these never return null to the JSON consumer
	@JsonProperty("image1")
	public String getImage1() { return image1; }
	public void setImage1(String image1) { this.image1 = image1; }

	@JsonProperty("image2")
	public String getImage2() { return image2; }
	public void setImage2(String image2) { this.image2 = image2; }

	@JsonProperty("image3")
	public String getImage3() { return image3; }
	public void setImage3(String image3) { this.image3 = image3; }

	@JsonProperty("image")
	public String getImage(){ return image; }
	public void setImage(String image){ this.image = image; }

	// Add snake_case aliases so JSON contains image_1/image_2/image_3 as well as camelCase
	@JsonProperty("image_1")
	public String getImage_1() { return getImage1(); }
	@JsonProperty("image_2")
	public String getImage_2() { return getImage2(); }
	@JsonProperty("image_3")
	public String getImage_3() { return getImage3(); }

	// Add JSON-friendly accessors for frontend expectations
	// returns a single preview image (prefers image, then image1..image3)
	@JsonProperty("imagePreview")
	public String getImagePreview() {
		if (this.image != null && !this.image.isBlank()) return this.image;
		if (this.image1 != null && !this.image1.isBlank()) return this.image1;
		if (this.image2 != null && !this.image2.isBlank()) return this.image2;
		if (this.image3 != null && !this.image3.isBlank()) return this.image3;
		return "";
	}

	// returns an array/list of images in fixed positions (image, image1, image2, image3)
	@JsonProperty("images")
	public List<String> getImages() {
		// Always return exactly 4 entries, preserving positions and using empty string for missing values
		return Arrays.asList(
			this.image == null ? "" : this.image,
			this.image1 == null ? "" : this.image1,
			this.image2 == null ? "" : this.image2,
			this.image3 == null ? "" : this.image3
		);
	}
}
