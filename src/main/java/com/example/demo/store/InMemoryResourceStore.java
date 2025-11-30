package com.example.demo.store;

import com.example.demo.dto.ResourceDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Component
public class InMemoryResourceStore {

    private static final Logger logger = LoggerFactory.getLogger(InMemoryResourceStore.class);

    private final Map<String, ResourceDTO> byId = new HashMap<>();
    private final List<ResourceDTO> all = new ArrayList<>();

    public InMemoryResourceStore() {
        seed();
        logger.info("Seeded {} resources into InMemoryResourceStore", all.size());
    }

    private void add(ResourceDTO resource) {
        byId.put(resource.id(), resource);
        all.add(resource);
    }

    private void seed() {
        add(new ResourceDTO(
                "cs-tutoring",
                "CS Tutoring Center",
                "Tutoring",
                "FAMU Science Building Room 210",
                "https://famu.edu/cs-tutoring",
                List.of("cs", "programming", "java", "python")
        ));

        add(new ResourceDTO(
                "math-lab",
                "Math Learning Lab",
                "Lab",
                "Jackson Hall Room 101",
                "https://famu.edu/math-lab",
                List.of("math", "calculus", "algebra", "tutoring")
        ));

        add(new ResourceDTO(
                "writing-center",
                "Writing Resource Center",
                "Tutoring",
                "Library Lower Level",
                "https://famu.edu/writing-center",
                List.of("writing", "essays", "resume", "english")
        ));

        add(new ResourceDTO(
                "advising-general",
                "General Academic Advising",
                "Advising",
                "Student Success Center",
                "https://famu.edu/advising",
                List.of("advising", "schedule", "registration", "degree plan")
        ));

        add(new ResourceDTO(
                "career-center",
                "Career and Professional Development Center",
                "Advising",
                "Career Center Building",
                "https://famu.edu/career-center",
                List.of("internships", "resume", "career", "mock interview")
        ));

        add(new ResourceDTO(
                "cs-lab",
                "CS Open Lab",
                "Lab",
                "CS Building Lab 305",
                "https://famu.edu/cs-lab",
                List.of("cs", "hardware", "linux", "software")
        ));

        add(new ResourceDTO(
                "stem-center",
                "STEM Student Success Center",
                "Tutoring",
                "STEM Complex",
                "https://famu.edu/stem-center",
                List.of("stem", "tutoring", "study groups", "chemistry")
        ));
    }

    public List<ResourceDTO> findAll() {
        return List.copyOf(all);
    }

    public Optional<ResourceDTO> findById(String id) {
        return Optional.ofNullable(byId.get(id));
    }

    public List<ResourceDTO> findByFilters(Optional<String> category, Optional<String> q) {
        return all.stream()
                .filter(resource -> category
                        .map(c -> resource.category() != null
                                && resource.category().equalsIgnoreCase(c))
                        .orElse(true)
                )
                .filter(resource -> q
                        .map(query -> {
                            String qLower = query.toLowerCase(Locale.ROOT);
                            boolean nameMatch = resource.name() != null
                                    && resource.name().toLowerCase(Locale.ROOT).contains(qLower);

                            boolean tagsMatch = resource.tags() != null &&
                                    resource.tags().stream()
                                            .filter(Objects::nonNull)
                                            .map(tag -> tag.toLowerCase(Locale.ROOT))
                                            .anyMatch(tag -> tag.contains(qLower));

                            return nameMatch || tagsMatch;
                        })
                        .orElse(true)
                )
                .collect(Collectors.toList());
    }
}