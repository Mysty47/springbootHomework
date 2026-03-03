package com.example.demo.controller;

import com.example.demo.model.Student;
import com.example.demo.service.StudentService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StudentController.class)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private StudentService service;

    @Test
    void testGetAll() throws Exception {
        when(service.findAll()).thenReturn(
                List.of(new Student(1L, "Ivan", "ivan@test.com", 20))
        );

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Ivan"));
    }

    @Test
    void testGetById() throws Exception {
        Student student = new Student(1L, "Ivan", "ivan@test.com", 20);

        when(service.findById(1L)).thenReturn(student);

        mockMvc.perform(get("/students/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("ivan@test.com"));
    }

    @Test
    void testGetAllEmpty() throws Exception {
        when(service.findAll()).thenReturn(List.of());

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void testUpdateStudent() throws Exception {
        Student updated = new Student(1L, "New", "new@test.com", 25);

        when(service.save(any(Student.class))).thenReturn(updated);

        mockMvc.perform(put("/students/1")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("New"));
    }

    @Test
    void testGetByIdNotFound() throws Exception {
        when(service.findById(1L))
                .thenThrow(new ResponseStatusException(HttpStatus.NOT_FOUND));

        mockMvc.perform(get("/students/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testCreateStudent() throws Exception {
        Student student = new Student(null, "Ivan", "ivan@test.com", 20);
        Student saved = new Student(1L, "Ivan", "ivan@test.com", 20);

        when(service.save(any(Student.class))).thenReturn(saved);

        mockMvc.perform(post("/students")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L));
    }

    @Test
    void testDeleteStudent() throws Exception {
        doNothing().when(service).delete(1L);

        mockMvc.perform(delete("/students/1"))
                .andExpect(status().isOk());

        verify(service, times(1)).delete(1L);
    }
}