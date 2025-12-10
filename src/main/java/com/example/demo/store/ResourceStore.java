package com.example.demo.store;

import org.springframework.stereotype.Component;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class ResourceStore {

    // Internal model class (Just for storage)
    public static class ResourceInternal {
        public Long id;
        public String name;
        public Long categoryId;
        public Long locationId;

        public ResourceInternal(Long id, String name, Long categoryId, Long locationId) {
            this.id = id;
            this.name = name;
            this.categoryId = categoryId;
            this.locationId = locationId;
        }
    }

    private final Map<Long, ResourceInternal> map = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public ResourceInternal create(String name, Long catId, Long locId) {
        Long id = nextId.getAndIncrement();
        ResourceInternal r = new ResourceInternal(id, name, catId, locId);
        map.put(id, r);
        return r;
    }

    public List<ResourceInternal> findAll() {
        return new ArrayList<>(map.values());
    }

    public Optional<ResourceInternal> findById(Long id) {
        return Optional.ofNullable(map.get(id));
    }

    public void update(Long id, String name, Long catId, Long locId) {
        map.put(id, new ResourceInternal(id, name, catId, locId));
    }

    public void delete(Long id) {
        map.remove(id);
    }
}