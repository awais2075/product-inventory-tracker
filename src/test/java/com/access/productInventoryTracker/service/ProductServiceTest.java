package com.access.productInventoryTracker.service;

import com.access.productInventoryTracker.dto.ProductDTO;
import com.access.productInventoryTracker.model.Product;
import com.access.productInventoryTracker.repository.ProductRepository;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    private List<Product> mockProducts;

    @BeforeEach
    public void setupMockProducts() {
        mockProducts = Arrays.asList(
            new Product(1L, "Laptop", 1500.0, "Electronics", true),
            new Product(2L, "Smartphone", 800.0, "Electronics", false),
            new Product(3L, "Coffee Maker", 100.0, "Home Appliances", true),
            new Product(4L, "Blender", 150.0, "Home Appliances", true),
            new Product(5L, "T-Shirt", 30.0, "Apparel", true),
            new Product(6L, "Jeans", 45.0, "Apparel", true),
            new Product(7L, "Desk Lamp", 89.99, "Home Appliances", false),
            new Product(8L, "Wall Art", 120.0, "Home Decor", true),
            new Product(9L, "Sneakers", 75.0, "Apparel", true),
            new Product(10L, "Wristwatch", 250.0, "Accessories", false),
            new Product(11L, "Backpack", 60.0, "Accessories", true),
            new Product(12L, "Microwave Oven", 99.0, "Home Appliances", false),
            new Product(13L, "Floor Rug", 150.0, "Home Decor", true),
            new Product(14L, "Speaker", 300.0, "Electronics", true),
            new Product(15L, "E-reader", 200.0, "Electronics", false),
            new Product(16L, "Gaming Console", 499.99, "Electronics", true),
            new Product(17L, "Office Chair", 220.0, "Office Supplies", true),
            new Product(18L, "Pen Set", 29.99, "Office Supplies", true),
            new Product(19L, "Mountain Bike", 489.0, "Outdoor", true),
            new Product(20L, "Camping Tent", 270.0, "Outdoor", false)
        );

        when(productRepository.findAll()).thenReturn(mockProducts);
    }

    // Your tests here...

    @Test
    public void shouldReturnProducts_WhenGivenPriceRangeIsValid() {
        var expectedProducts = Arrays.asList(
                new ProductDTO(19L, "Mountain Bike", 489.0, "outdoor", true),
                new ProductDTO(16L, "Gaming Console", 499.99, "electronics", true)
        );

        var actualProducts = productService.getProductsByPriceRange(400.0, 500.0);

        assertEquals(expectedProducts.size(), actualProducts.size());
        assertTrue(expectedProducts.containsAll(actualProducts) && actualProducts.containsAll(expectedProducts));
    }

    @Test
    public void shouldReturnEmptyProductsList_WhenGivenPriceRangeIsInvalid() {
        var expectedProducts = List.of();

        var actualProducts = productService.getProductsByPriceRange(490.0, 495.0);

        assertEquals(expectedProducts.size(), actualProducts.size());
        assertTrue(expectedProducts.containsAll(actualProducts) && actualProducts.containsAll(expectedProducts));
    }

    @Test
    public void shouldReturnIllegalArgumentException_WhenMinOrMaxPriceIsInfinite() {
        var exception = assertThrows(IllegalArgumentException.class, () -> productService.getProductsByPriceRange(1.00 / 0.0, 10.0));
        assertEquals("Price range must be finite numbers.", exception.getMessage());
    }

    @Test
    public void shouldReturnIllegalArgumentException_WhenMinOrMaxPriceIsNegative() {
        var exception = assertThrows(IllegalArgumentException.class, () -> productService.getProductsByPriceRange(-1.00, 10.0));
        assertEquals("Price range cannot be negative.", exception.getMessage());
    }

    @Test
    public void shouldReturnIllegalArgumentException_WhenMinPriceIsGreaterThanMaxPrice() {
        var exception = assertThrows(IllegalArgumentException.class, () -> productService.getProductsByPriceRange(20.00, 10.0));
        assertEquals("min price must be <= max price.", exception.getMessage());
    }

    @Test
    public void shouldReturnAvailableProducts_WhenProductsAvailabilityTrue() {
        var expectedProducts = Arrays.asList(
                new ProductDTO(1L, "Laptop", 1500.0, "electronics", true),
                new ProductDTO(3L, "Coffee Maker", 100.0, "home appliances", true),
                new ProductDTO(4L, "Blender", 150.0, "home appliances", true),
                new ProductDTO(5L, "T-Shirt", 30.0, "apparel", true),
                new ProductDTO(6L, "Jeans", 45.0, "apparel", true),
                new ProductDTO(8L, "Wall Art", 120.0, "home decor", true),
                new ProductDTO(9L, "Sneakers", 75.0, "apparel", true),
                new ProductDTO(11L, "Backpack", 60.0, "accessories", true),
                new ProductDTO(13L, "Floor Rug", 150.0, "home decor", true),
                new ProductDTO(14L, "Speaker", 300.0, "electronics", true),
                new ProductDTO(16L, "Gaming Console", 499.99, "electronics", true),
                new ProductDTO(17L, "Office Chair", 220.0, "office supplies", true),
                new ProductDTO(18L, "Pen Set", 29.99, "office supplies", true),
                new ProductDTO(19L, "Mountain Bike", 489.0, "outdoor", true)
        );

        var actualProducts = productService.getProductsByAvailability(true);

        assertEquals(expectedProducts.size(), actualProducts.size());
        assertTrue(expectedProducts.containsAll(actualProducts) && actualProducts.containsAll(expectedProducts));
    }

    @Test
    public void shouldReturnAvailableProducts_WhenProductsAvailabilityFalse() {
        var expectedProducts = Arrays.asList(
                new ProductDTO(2L, "Smartphone", 800.0, "electronics", false),
                new ProductDTO(7L, "Desk Lamp", 89.99, "home appliances", false),
                new ProductDTO(10L, "Wristwatch", 250.0, "accessories", false),
                new ProductDTO(12L, "Microwave Oven", 99.0, "home appliances", false),
                new ProductDTO(15L, "E-reader", 200.0, "electronics", false),
                new ProductDTO(20L, "Camping Tent", 270.0, "outdoor", false)
        );

        var actualProducts = productService.getProductsByAvailability(false);

        assertEquals(expectedProducts.size(), actualProducts.size());
        assertTrue(expectedProducts.containsAll(actualProducts) && actualProducts.containsAll(expectedProducts));
    }

    @Test
    public void shouldReturnAllProducts_WhenProductsAvailabilityTrueAndFalse() {
        var availableProducts = productService.getProductsByAvailability(true);
        var unavailableProducts = productService.getProductsByAvailability(false);

        var availableIds = availableProducts.stream().map(ProductDTO::getId).collect(Collectors.toSet());
        var unavailableIds = unavailableProducts.stream().map(ProductDTO::getId).collect(Collectors.toSet());

        assertTrue(availableProducts.stream().allMatch(ProductDTO::isAvailable));
        assertTrue(unavailableProducts.stream().noneMatch(ProductDTO::isAvailable));

        assertTrue(availableIds.stream().noneMatch(unavailableIds::contains));
        assertEquals(mockProducts.size(), availableIds.size() + unavailableIds.size());
    }

    @Test
    public void shouldReturnProductsFilteredByCategory_WhenGivenCategoryIsValid() {
        var category = "Outdoor";
        var expectedProducts = Arrays.asList(
                new ProductDTO(19L, "Mountain Bike", 489.0, "outdoor", true),
                new ProductDTO(20L, "Camping Tent", 270.0, "outdoor", false)
        );

        var actualProducts = productService.getProductsByCategory(category);

        assertEquals(expectedProducts.size(), actualProducts.size());
        assertTrue(expectedProducts.containsAll(actualProducts) && actualProducts.containsAll(expectedProducts));
    }

    @Test
    public void shouldReturnEmptyProductsList_WhenCategoryIsAbsent() {
        var category = "Invalid";
        var expectedProducts = List.of();

        var actualProducts = productService.getProductsByCategory(category);

        assertEquals(expectedProducts.size(), actualProducts.size());
        assertTrue(expectedProducts.containsAll(actualProducts) && actualProducts.containsAll(expectedProducts));
    }

    @Test
    public void shouldReturnEmptyProductsList_WhenCategoryIsNull() {
        String category = null;
        var expectedProducts = List.of();

        var actualProducts = productService.getProductsByCategory(category);

        assertEquals(expectedProducts.size(), actualProducts.size());
        assertTrue(expectedProducts.containsAll(actualProducts) && actualProducts.containsAll(expectedProducts));
    }
}