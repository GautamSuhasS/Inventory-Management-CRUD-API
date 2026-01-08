package com.example.inventorymanagementsystem.dto;

import java.util.UUID;

import lombok.Data;

@Data
public class ProductResponseDTO {
	
	private UUID id;
	private String name;
	private String category;
	private Float price;
	private Integer quantity;
}
