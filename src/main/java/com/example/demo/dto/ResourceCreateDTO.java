package com.example.demo.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

public class ResourceCreateDTO {
    @NotBlank(message = "Name is required")
    private String name;

    @NotNull(message = "CategoryId is required")
    private Long categoryId;

    @NotNull(message = "LocationId is required")
    private Long locationId;

    // Getters & Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }
    public Long getLocationId() { return locationId; }
    public void setLocationId(Long locationId) { this.locationId = locationId; }
}