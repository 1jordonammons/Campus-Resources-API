package com.example.demo.store;

import com.example.demo.dto.CategoryDTO;
import org.springframework.stereotype.Component;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.*;

@Component
public class CategoryStore {
    private final Map<Long, CategoryDTO> map = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public CategoryStore() {
        create(new CategoryDTO(null, "Tutoring"));
        create(new CategoryDTO(null, "Advising"));
        create(new CategoryDTO(null, "Health"));
    }

    public CategoryDTO create(CategoryDTO dto) {
        dto.setId(nextId.getAndIncrement());
        map.put(dto.getId(), dto);
        return dto;
    }

    public List<CategoryDTO> findAll() {
        return new ArrayList<>(map.values());
    }

    public Optional<CategoryDTO> findById(Long id) {
        return Optional.ofNullable(map.get(id));
    }

    public void update(Long id, CategoryDTO dto) {
        dto.setId(id);
        map.put(id, dto);
    }

    public void delete(Long id) {
        map.remove(id);
    }
}