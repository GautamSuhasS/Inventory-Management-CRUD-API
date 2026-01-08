package com.example.inventorymanagementsystem.repository;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.example.inventorymanagementsystem.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product,UUID> {
	
	List<Product> findByNameContainingIgnoreCase(String name);
	
	List<Product> findByCategory(String category);
	
	List<Product> findByPriceBetween(Integer min , Integer max);
	
	@Query("SELECT p from Product p WHERE " + 
		   "(:name IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%',:name,'%'))) AND " +
		   "(:category is NULL OR p.category = :category) AND " +
		   "(:minPrice IS NULL OR p.price >= :minPrice) AND " +
		   "(:maxPrice IS NULL OR p.price <= :maxPrice) ")
	List<Product> searchandfilter(
			@Param("name") String name,
			@Param("category") String category,
			@Param("minPrice") Integer minPrice,
			@Param("maxPrice") Integer maxPrice
	);
}
