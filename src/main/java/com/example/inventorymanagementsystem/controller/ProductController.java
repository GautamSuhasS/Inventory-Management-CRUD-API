package com.example.inventorymanagementsystem.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import com.example.inventorymanagementsystem.dto.ProductRequestDTO;
import com.example.inventorymanagementsystem.dto.ProductResponseDTO;
import com.example.inventorymanagementsystem.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/product")
public class ProductController {
	
	private ProductService service;
	
	ProductController(ProductService service){
		this.service = service;
	}
	
	@PostMapping()
	public ProductResponseDTO tocreateproduct(@Valid @RequestBody ProductRequestDTO product ) {
		return service.CreateProduct(product);
	}
	
	@GetMapping("/{id}")
	public ProductResponseDTO togetproductbyid(@PathVariable UUID id) {
		return service.GetProductById(id);
	}
	
	@PutMapping("/{id}")
	public ProductResponseDTO toupdatebyid(@PathVariable UUID id, @Valid @RequestBody ProductRequestDTO product) {
		ProductResponseDTO existing = service.UpdateProductById(id, product);
		return existing;
	}
	
	@DeleteMapping("/{id}")
	public Boolean todeletebyide(@PathVariable UUID id) {
		Boolean val = service.DeleteProductById(id);
		return val;
	}
	
	@GetMapping
	public Page<ProductResponseDTO> getallproduct(@RequestParam(defaultValue = "0") Integer page,
												  @RequestParam(defaultValue = "10") Integer size){
		return service.GetAllStudent(page, size);
	}

    @GetMapping("/search")
    public List<ProductResponseDTO> search(@RequestParam String name) {
        return service.searchproduct(name);
    }

   
    @GetMapping("/filter")
    public List<ProductResponseDTO> filter(@RequestParam String category) {
        return service.filterByCategory(category);
    }

    @GetMapping("/query")
    public List<ProductResponseDTO> query(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Integer minPrice,
            @RequestParam(required = false) Integer maxPrice) {

        return service.searchAndFilter(name, category, minPrice, maxPrice);
    }
}
