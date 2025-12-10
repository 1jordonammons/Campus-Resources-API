package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;

public class LocationDTO {
    private Long id;

    @NotBlank(message = "Building name is required")
    private String building;

    @NotBlank(message = "Room number is required")
    private String room;

    public LocationDTO() {}
    public LocationDTO(Long id, String building, String room) {
        this.id = id;
        this.building = building;
        this.room = room;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getBuilding() { return building; }
    public void setBuilding(String building) { this.building = building; }
    public String getRoom() { return room; }
    public void setRoom(String room) { this.room = room; }
}