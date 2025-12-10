package com.example.demo.store;

import com.example.demo.dto.LocationDTO;
import org.springframework.stereotype.Component;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class LocationStore {
    private final Map<Long, LocationDTO> map = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public LocationStore() {
        // Seed data
        create(new LocationDTO(null, "Tech Building", "101"));
        create(new LocationDTO(null, "Library", "304"));
        create(new LocationDTO(null, "Student Union", "200"));
    }

    public LocationDTO create(LocationDTO dto) {
        dto.setId(nextId.getAndIncrement());
        map.put(dto.getId(), dto);
        return dto;
    }

    public List<LocationDTO> findAll() {
        return new ArrayList<>(map.values());
    }

    public Optional<LocationDTO> findById(Long id) {
        return Optional.ofNullable(map.get(id));
    }

    public void update(Long id, LocationDTO dto) {
        dto.setId(id);
        map.put(id, dto);
    }

    public void delete(Long id) {
        map.remove(id);
    }
}