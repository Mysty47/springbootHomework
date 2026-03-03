package com.example.demo.service;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository repository;

    @InjectMocks
    private StudentService service;

    @Test
    void testFindAll() {
        when(repository.findAll()).thenReturn(List.of(new Student(1L, "Ivan", "ivan@test.com", 20)));
        List<Student> students = service.findAll();
        assertEquals(1, students.size());
        assertEquals("Ivan", students.get(0).getName());
    }

    @Test
    void testFindById() {
        Student s = new Student(1L, "Ivan", "ivan@test.com", 20);
        when(repository.findById(1L)).thenReturn(Optional.of(s));
        Student result = service.findById(1L);
        assertEquals("Ivan", result.getName());
    }

    @Test
    void testFindByIdNotFound() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResponseStatusException.class,
                () -> service.findById(1L));
    }


    @Test
    void testSave() {
        Student s = new Student(null, "Maria", "maria@test.com", 22);
        when(repository.save(s)).thenReturn(new Student(2L, "Maria", "maria@test.com", 22));
        Student saved = service.save(s);
        assertNotNull(saved.getId());
        assertEquals("Maria", saved.getName());
    }

    @Test
    void testDelete() {
        doNothing().when(repository).deleteById(1L);
        service.delete(1L);
        verify(repository, times(1)).deleteById(1L);
    }
}