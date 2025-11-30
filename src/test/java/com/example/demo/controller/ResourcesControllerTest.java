package com.example.demo.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ResourcesControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void listResources_noFilters_returnsAll() throws Exception {
        mockMvc.perform(get("/api/resources"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", isA(java.util.List.class)))
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(5))));
    }

    @Test
    void getResourceById_knownId_returnsExpectedName() throws Exception {
        mockMvc.perform(get("/api/resources/cs-tutoring"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("CS Tutoring Center"));
    }

    @Test
    void listResources_withCategoryFilter_returnsOnlyThatCategory() throws Exception {
        mockMvc.perform(get("/api/resources").param("category", "Tutoring"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].category", everyItem(equalTo("Tutoring"))));
    }
}