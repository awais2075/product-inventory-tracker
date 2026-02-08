package com.access.productInventoryTracker.dto;

import java.util.Objects;

public class ProductDTO {
    private Long id;
    private String name;
    private double price;
    private String category;
    private boolean available;

    // Constructor, getters and setters
    public ProductDTO(Long id, String name, double price, String category, boolean available) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.available = available;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public boolean isAvailable() {
        return available;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ProductDTO)) return false;
        ProductDTO that = (ProductDTO) o;
        return Double.compare(price, that.price) == 0 && available == that.available && Objects.equals(id, that.id) && Objects.equals(name, that.name) && Objects.equals(category, that.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, price, category, available);
    }
}
