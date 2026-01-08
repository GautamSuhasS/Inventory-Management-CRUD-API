package com.example.inventorymanagementsystem.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.example.inventorymanagementsystem.dto.ProductRequestDTO;
import com.example.inventorymanagementsystem.dto.ProductResponseDTO;
import com.example.inventorymanagementsystem.exception.ProductNotFoundException;
import com.example.inventorymanagementsystem.model.Product;
import com.example.inventorymanagementsystem.repository.ProductRepository;

@Service
public class ProductService {
	
	private ProductRepository repo;
	
	ProductService(ProductRepository repo){
		this.repo = repo;
	}
	
	@Autowired
	private ModelMapper mapper;
	
	private ProductResponseDTO toresponse(Product product) {
		return mapper.map(product,ProductResponseDTO.class);
	}
	
	private Product toentity(ProductRequestDTO product) {
		return mapper.map(product,Product.class);
	}
	
	public ProductResponseDTO CreateProduct(ProductRequestDTO product) {
		Product existing = toentity(product);
		repo.save(existing);
		return toresponse(existing);
	}
	
	public ProductResponseDTO GetProductById(UUID id) {
	    Product product = repo.findById(id)
	            .orElseThrow(() ->
	                    new ProductNotFoundException("Product not found with id: " + id)
	            );
		
		return toresponse(product);
	}
	
	public ProductResponseDTO UpdateProductById(UUID id,ProductRequestDTO Updated) {
		Optional<Product> existing = repo.findById(id);
		if(existing.isEmpty()) {
			return null;
		}
		existing.get().setName(Updated.getName());
		existing.get().setCategory(Updated.getCategory());
		existing.get().setPrice(Updated.getPrice());
		existing.get().setQuantity(Updated.getQuantity());
		
		Product updated = repo.save(existing.get());
		return toresponse(updated);
	}
	
	public Boolean DeleteProductById(UUID id) {
		Optional<Product> existing = repo.findById(id);
		if(existing.isEmpty()) return false;
		repo.delete(existing.get());
		return true;

	}
	
	public Page<ProductResponseDTO> GetAllStudent(int page, int size){
		Pageable pageable = PageRequest.of(page, size,Sort.by("name").ascending());
		Page<Product> product = repo.findAll(pageable);
		return product.map(this::toresponse);
	}
	
	public List<ProductResponseDTO> searchproduct(String name){
		return repo.findByNameContainingIgnoreCase(name).stream().map(this::toresponse).toList();
	}
    public List<ProductResponseDTO> filterByCategory(String category) {
        return repo.findByCategory(category)
                   .stream()
                   .map(this::toresponse)
                   .collect(Collectors.toList());
    }

    public List<ProductResponseDTO> filterByPriceRange(Integer min, Integer max) {
        return repo.findByPriceBetween(min, max)
                   .stream()
                   .map(this::toresponse)
                   .collect(Collectors.toList());
    }


    public List<ProductResponseDTO> searchAndFilter(
            String name,
            String category,
            Integer minPrice,
            Integer maxPrice) {

        return repo.searchandfilter(name, category, minPrice, maxPrice)
                   .stream()
                   .map(this::toresponse)
                   .collect(Collectors.toList());
    	}
}
