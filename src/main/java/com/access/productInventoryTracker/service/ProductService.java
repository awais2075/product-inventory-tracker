package com.access.productInventoryTracker.service;

import com.access.productInventoryTracker.dto.ProductDTO;
import com.access.productInventoryTracker.model.Product;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.access.productInventoryTracker.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    
    // Helper method to convert Product to ProductDTO
    private ProductDTO convertToDTO(Product product) {
        return new ProductDTO(
            product.getId(),
            product.getName(),
            product.getPrice(),
            normalizeCategory(product.getCategory()),
            product.isAvailable()
        );
    }

    private String normalizeCategory(String category) {
        return Optional.ofNullable(category)
                .map(c -> c.trim().toLowerCase())
                .orElse("");
    }
    
    // Get all products as DTOs
    public List<ProductDTO> getAllProducts() {
        return productRepository.findAll().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    // Your filtering methods here...

    // AI Generated
    public List<ProductDTO> getProductsByCategory(String category) {
        if (Objects.isNull(category)) {
            return List.of();
        }

        return productRepository.findAll().stream()
                .filter(product -> product.getCategory().equalsIgnoreCase(category))
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }


    public List<ProductDTO> getProductsByPriceRange(double min, double max) {
        validatePriceRange(min, max);

        return productRepository.findAll().stream()
                .filter(product -> product.getPrice() >= min && product.getPrice() <= max)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private void validatePriceRange(double min, double max) {
        if (!Double.isFinite(min) || !Double.isFinite(max)) {
            throw new IllegalArgumentException("Price range must be finite numbers.");
        }
        if (min < 0 || max < 0) {
            throw new IllegalArgumentException("Price range cannot be negative.");
        }
        if (min > max) {
            throw new IllegalArgumentException("min price must be <= max price.");
        }
    }

    public List<ProductDTO> getProductsByAvailability(boolean available) {
        return productRepository.findAll().stream()
                .filter(product -> product.isAvailable() == available)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

}
