package com.example.demo.service;

import com.example.demo.dto.ResourceDTO;
import com.example.demo.store.InMemoryResourceStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResourceService {

    private final InMemoryResourceStore store;

    public ResourceService(InMemoryResourceStore store) {
        this.store = store;
    }

    public List<ResourceDTO> getResources(Optional<String> category, Optional<String> q) {
        if (category.isEmpty() && q.isEmpty()) {
            return store.findAll();
        }
        return store.findByFilters(category, q);
    }

    public Optional<ResourceDTO> getResourceById(String id) {
        return store.findById(id);
    }
}