package com.example.demo.controller;

import com.example.demo.dto.ResourceDTO;
import com.example.demo.service.ResourceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/resources")
public class ResourcesController {

    private static final Logger logger = LoggerFactory.getLogger(ResourcesController.class);

    private final ResourceService service;

    public ResourcesController(ResourceService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<ResourceDTO>> listResources(
            @RequestParam(name = "category", required = false) String category,
            @RequestParam(name = "q", required = false) String q
    ) {
        Optional<String> categoryOpt = Optional.ofNullable(category);
        Optional<String> qOpt = Optional.ofNullable(q);

        logger.info("GET /api/resources called with category={}, q={}",
                categoryOpt.orElse(null), qOpt.orElse(null));

        List<ResourceDTO> resources = service.getResources(categoryOpt, qOpt);
        return ResponseEntity.ok(resources);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResourceDTO> getResourceById(@PathVariable String id) {
        logger.info("GET /api/resources/{} called", id);

        return service.getResourceById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}