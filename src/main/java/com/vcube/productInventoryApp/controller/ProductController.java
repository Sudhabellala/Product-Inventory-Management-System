package com.vcube.productInventoryApp.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.productInventoryApp.dto.ProductRequestDTO;
import com.vcube.productInventoryApp.dto.ProductResponseDTO;
import com.vcube.productInventoryApp.service.ProductService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


@CrossOrigin(origins = "http://localhost:3000")

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
	private final ProductService service;

//	http://localhost:9191/api/products	
    @PostMapping
    public ProductResponseDTO add(@Valid @RequestBody ProductRequestDTO dto) {
        return service.addProduct(dto);
    }

//	http://localhost:9191/api/products
    @GetMapping
    public Page<ProductResponseDTO> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return service.getAll(page, size);
    }

//	http://localhost:9191/api/products/1    
    @GetMapping("/{id}")
    public ProductResponseDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }
    
//	http://localhost:9191/api/products/2
    @PutMapping("/{id}")
    public ProductResponseDTO update(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequestDTO dto) {
        return service.updateProduct(id, dto);
    }

//	http://localhost:9191/api/products/3    
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteProduct(id);
        return "Product deleted successfully";
    }

//	http://localhost:9191/api/products/increase/8/20    
    @PutMapping("/increase/{id}/{qty}")
    public ProductResponseDTO increase(@PathVariable Long id,
                                       @PathVariable Integer qty) {
        return service.increaseStock(id, qty);
    }

//	http://localhost:9191/api/products/decrease/3/30    
    @PutMapping("/decrease/{id}/{qty}")
    public ProductResponseDTO decrease(@PathVariable Long id,
                                       @PathVariable Integer qty) {
        return service.decreaseStock(id, qty);
    }
    
//	http://localhost:9191/api/products/category/Electronics
    @GetMapping("/category/{category}")
    public List<ProductResponseDTO> searchByCategory(
            @PathVariable String category) {
        return service.searchByCategory(category);
    }

//	http://localhost:9191/api/products/lowstock/5
    @GetMapping("/lowstock/{limit}")
    public List<ProductResponseDTO> lowStock(
            @PathVariable Integer limit) {
        return service.getLowStock(limit);
    }
}
