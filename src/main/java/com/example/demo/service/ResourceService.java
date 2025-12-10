package com.example.demo.service;

import com.example.demo.dto.*;
import com.example.demo.exception.InvalidReferenceException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.store.CategoryStore;
import com.example.demo.store.LocationStore;
import com.example.demo.store.ResourceStore;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ResourceService {
    private final ResourceStore store;
    private final CategoryStore categoryStore;
    private final LocationStore locationStore;

    public ResourceService(ResourceStore store, CategoryStore categoryStore, LocationStore locationStore) {
        this.store = store;
        this.categoryStore = categoryStore;
        this.locationStore = locationStore;
    }

    public ResourceDTO create(ResourceCreateDTO input) {
        if (categoryStore.findById(input.getCategoryId()).isEmpty()) {
            throw new InvalidReferenceException("Category ID " + input.getCategoryId() + " does not exist.");
        }
        if (locationStore.findById(input.getLocationId()).isEmpty()) {
            throw new InvalidReferenceException("Location ID " + input.getLocationId() + " does not exist.");
        }

        var internal = store.create(input.getName(), input.getCategoryId(), input.getLocationId());
        return convert(internal);
    }

    public ResourceDTO getById(Long id) {
        var internal = store.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Resource not found: " + id));
        return convert(internal);
    }

    public PageResponse<ResourceDTO> getAll(int page, int size, String sortBy) {
        List<ResourceDTO> allExpanded = store.findAll().stream()
                .map(this::convert)
                .collect(Collectors.toList());

        Comparator<ResourceDTO> comparator = Comparator.comparing(ResourceDTO::getName, String.CASE_INSENSITIVE_ORDER);

        List<ResourceDTO> paged = allExpanded.stream()
                .sorted(comparator)
                .skip((long) page * size)
                .limit(size)
                .collect(Collectors.toList());

        return new PageResponse<>(paged, page, size, allExpanded.size());
    }

    public ResourceDTO update(Long id, ResourceCreateDTO input) {
        if (store.findById(id).isEmpty()) throw new ResourceNotFoundException("Resource not found");

        if (categoryStore.findById(input.getCategoryId()).isEmpty()) {
            throw new InvalidReferenceException("Invalid Category ID");
        }
        if (locationStore.findById(input.getLocationId()).isEmpty()) {
            throw new InvalidReferenceException("Invalid Location ID");
        }

        store.update(id, input.getName(), input.getCategoryId(), input.getLocationId());
        return getById(id);
    }

    public void delete(Long id) {
        if (store.findById(id).isEmpty()) throw new ResourceNotFoundException("Resource not found");
        store.delete(id);
    }

    private ResourceDTO convert(ResourceStore.ResourceInternal internal) {
        CategoryDTO cat = categoryStore.findById(internal.categoryId).orElse(null);
        LocationDTO loc = locationStore.findById(internal.locationId).orElse(null);
        return new ResourceDTO(internal.id, internal.name, cat, loc);
    }
}