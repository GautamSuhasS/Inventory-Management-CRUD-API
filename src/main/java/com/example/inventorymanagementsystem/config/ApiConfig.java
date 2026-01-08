package com.example.inventorymanagementsystem.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.*;

@Configuration
public class ApiConfig {
	@Bean
	public ModelMapper modelmapper() {
		return new ModelMapper();
	}
}
