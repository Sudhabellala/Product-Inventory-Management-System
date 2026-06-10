package com.vcube.productInventoryApp.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vcube.productInventoryApp.dto.ProductRequestDTO;
import com.vcube.productInventoryApp.dto.ProductResponseDTO;
import com.vcube.productInventoryApp.exception.InsufficientStockException;
import com.vcube.productInventoryApp.exception.ResourceNotFoundException;
import com.vcube.productInventoryApp.model.Product;
import com.vcube.productInventoryApp.repo.ProductRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {
	private final ProductRepository repository;

    // Add Product
    @Transactional
    public ProductResponseDTO addProduct(ProductRequestDTO dto) {

        Product product = new Product();
        product.setName(dto.getName());
        product.setCategory(dto.getCategory());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());

        return map(repository.save(product));
    }

    // Get All (Pagination)
    public Page<ProductResponseDTO> getAll(int page, int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return repository.findAll(pageable).map(this::map);
    }

    // Get By ID
    public ProductResponseDTO getById(Long id) {

        Product product = repository.findById(id)
                .orElseThrow();

        return map(product);
    }

    // Update Product
    @Transactional
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO dto) {

        Product product = repository.findById(id)
                .orElseThrow();

        product.setName(dto.getName());
        product.setCategory(dto.getCategory());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());

        return map(product);
    }

    // Delete Product
    @Transactional
    public void deleteProduct(Long id) {

        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found");
        }

        repository.deleteById(id);
    }

    // Increase Stock
    @Transactional
    public ProductResponseDTO increaseStock(Long id, Integer qty) {

        Product product = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        product.setQuantity(product.getQuantity() + qty);

        return map(product);
    }

    // Decrease Stock
    @Transactional
    public ProductResponseDTO decreaseStock(Long id, Integer qty) {

        Product product = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        if (product.getQuantity() < qty) {
            throw new InsufficientStockException("Insufficient stock");
        }

        product.setQuantity(product.getQuantity() - qty);

        return map(product);
    }

    // Search By Category
    public List<ProductResponseDTO> searchByCategory(String category) {

        return repository.findByCategoryIgnoreCase(category)
                .stream()
                .map(this::map)
                .collect(Collectors.toList());
    }

    // Low Stock Products
    public List<ProductResponseDTO> getLowStock(Integer limit) {

        return repository.findLowStockProducts(limit)
                .stream()
                .map(this::map)
                .collect(Collectors.toList());
    }

    private ProductResponseDTO map(Product product) {

        return new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getCategory(),
                product.getPrice(),
                product.getQuantity()
        );
    }
}
