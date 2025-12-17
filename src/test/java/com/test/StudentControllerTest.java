package com.test;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testHealthCheck() throws Exception {
        mockMvc.perform(get("/test"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetAllStudents() throws Exception {
        mockMvc.perform(get("/test/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(4));
    }

    @Test
    void testGetOneStudent() throws Exception {
        mockMvc.perform(get("/test/all/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Tarunjeet"));
    }

    @Test
    void testAddOneStudent() throws Exception {
        String json = """
                {
                  "id":5,
                  "name":"Test",
                  "description":"Math",
                  "marks":88
                }
                """;

        mockMvc.perform(post("/test/addOne")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Test"));
    }

    @Test
    void testDeleteStudent() throws Exception {
        mockMvc.perform(delete("/test/delete/1"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetAverageMarks() throws Exception {
        mockMvc.perform(get("/test/averageMarks"))
                .andExpect(status().isOk());
    }
}
