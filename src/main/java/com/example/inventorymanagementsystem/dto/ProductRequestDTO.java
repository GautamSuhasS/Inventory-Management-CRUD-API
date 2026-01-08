package com.example.inventorymanagementsystem.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ProductRequestDTO {
	
	@NotBlank(message = "Name cannot be blank")
	private String name;	
	
	@NotBlank(message = "Category cannot be blank")
	private String category;
	
	@NotNull(message = "Price cannot be blank")
	@Min(value = 1,message = "Price should be above 1 Rs")
	private Float price;
	
	@NotNull(message = "Quantity cannot be blank")
	@Min(value = 1,message = "Quantity should be atleast 1")
	private Integer quantity;
	
}
