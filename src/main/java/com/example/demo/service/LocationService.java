package com.example.demo.service;

import com.example.demo.dto.LocationDTO;
import com.example.demo.dto.PageResponse;
import com.example.demo.exception.ReferentialIntegrityException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.store.LocationStore;
import com.example.demo.store.ResourceStore;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LocationService {
    private final LocationStore store;
    private final ResourceStore resourceStore;

    public LocationService(LocationStore store, ResourceStore resourceStore) {
        this.store = store;
        this.resourceStore = resourceStore;
    }

    public LocationDTO create(LocationDTO dto) {
        return store.create(dto);
    }

    public LocationDTO getById(Long id) {
        return store.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Location not found: " + id));
    }

    public PageResponse<LocationDTO> getAll(int page, int size, String sortBy) {
        List<LocationDTO> all = store.findAll();

        Comparator<LocationDTO> comparator = Comparator.comparing(LocationDTO::getBuilding, String.CASE_INSENSITIVE_ORDER);
        if ("-building".equals(sortBy)) comparator = comparator.reversed();

        List<LocationDTO> paged = all.stream()
                .sorted(comparator)
                .skip((long) page * size)
                .limit(size)
                .collect(Collectors.toList());

        return new PageResponse<>(paged, page, size, all.size());
    }

    public LocationDTO update(Long id, LocationDTO dto) {
        if (store.findById(id).isEmpty()) throw new ResourceNotFoundException("Location not found: " + id);
        store.update(id, dto);
        return dto;
    }

    public void delete(Long id) {
        if (store.findById(id).isEmpty()) throw new ResourceNotFoundException("Location not found: " + id);

        // CHECK INTEGRITY
        boolean inUse = resourceStore.findAll().stream()
                .anyMatch(r -> r.locationId.equals(id));

        if (inUse) {
            throw new ReferentialIntegrityException("Cannot delete Location " + id + " because it is in use.");
        }

        store.delete(id);
    }
}