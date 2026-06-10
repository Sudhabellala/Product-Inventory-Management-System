package com.vcube.productInventoryApp.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.vcube.productInventoryApp.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>{
	// Search by Category
    List<Product> findByCategoryIgnoreCase(String category);

    // Low Stock Products
    @Query("SELECT p FROM Product p WHERE p.quantity < :limit")
    List<Product> findLowStockProducts(@Param("limit") Integer limit);
}
