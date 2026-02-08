package com.access.productInventoryTracker.service;

import com.access.productInventoryTracker.dto.ProductDTO;
import com.access.productInventoryTracker.model.Product;
import java.util.List;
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
            product.getCategory().toLowerCase(),
            product.isAvailable()
        );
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
        return productRepository.findAll().stream()
            .flatMap(product -> {
                if (!product.getCategory().equalsIgnoreCase(category)) {
                    return Stream.of(convertToDTO(product));
                }
                return Stream.empty();
            })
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
