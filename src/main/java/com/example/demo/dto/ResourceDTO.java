package com.example.demo.dto;

public class ResourceDTO {
    private Long id;
    private String name;
    private CategoryDTO category;
    private LocationDTO location;

    public ResourceDTO(Long id, String name, CategoryDTO category, LocationDTO location) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.location = location;
    }

    // Getters only for response
    public Long getId() { return id; }
    public String getName() { return name; }
    public CategoryDTO getCategory() { return category; }
    public LocationDTO getLocation() { return location; }
}