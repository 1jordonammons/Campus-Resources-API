package com.example.demo.service;

import com.example.demo.dto.CategoryDTO;
import com.example.demo.dto.PageResponse;
import com.example.demo.exception.ReferentialIntegrityException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.store.CategoryStore;
import com.example.demo.store.ResourceStore;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryService {
    private final CategoryStore store;
    private final ResourceStore resourceStore;

    public CategoryService(CategoryStore store, ResourceStore resourceStore) {
        this.store = store;
        this.resourceStore = resourceStore;
    }

    public CategoryDTO create(CategoryDTO dto) {
        return store.create(dto);
    }

    public CategoryDTO getById(Long id) {
        return store.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + id));
    }

    public PageResponse<CategoryDTO> getAll(int page, int size, String sortBy) {
        List<CategoryDTO> all = store.findAll();
        Comparator<CategoryDTO> comparator = Comparator.comparing(CategoryDTO::getName, String.CASE_INSENSITIVE_ORDER);
        if ("-name".equals(sortBy)) comparator = comparator.reversed();

        List<CategoryDTO> paged = all.stream()
                .sorted(comparator)
                .skip((long) page * size)
                .limit(size)
                .collect(Collectors.toList());

        return new PageResponse<>(paged, page, size, all.size());
    }

    public CategoryDTO update(Long id, CategoryDTO dto) {
        if (store.findById(id).isEmpty()) throw new ResourceNotFoundException("Category not found: " + id);
        store.update(id, dto);
        return dto;
    }

    public void delete(Long id) {
        if (store.findById(id).isEmpty()) throw new ResourceNotFoundException("Category not found: " + id);

        boolean inUse = resourceStore.findAll().stream()
                .anyMatch(r -> r.categoryId.equals(id));

        if (inUse) {
            throw new ReferentialIntegrityException("Cannot delete Category " + id + " because it is in use.");
        }

        store.delete(id);
    }
}