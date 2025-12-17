package com.test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class StudentServiceTest {

    private StudentService service;

    @BeforeEach
    void setup() {
        service = new StudentService();
    }

    @Test
    void testGetAllStudents() {
        List<StudentModel> students = service.getAllStudents();
        assertEquals(4, students.size());
    }

    @Test
    void testGetOneById_Found() {
        StudentModel student = service.getOneById(1);
        assertNotNull(student);
        assertEquals("Tarunjeet", student.getName());
    }

    @Test
    void testGetOneById_NotFound() {
        StudentModel student = service.getOneById(100);
        assertNull(student);
    }

    @Test
    void testAddOneStudent() {
        StudentModel sm = new StudentModel(5, "New", "CS", 90.0);
        StudentModel result = service.addOneStudent(sm);
        assertEquals(5, result.getId());
        assertEquals(5, service.getAllStudents().size());
    }

    @Test
    void testAddManyStudents() {
        List<StudentModel> list = List.of(
                new StudentModel(6, "A", "X", 88),
                new StudentModel(7, "B", "Y", 77)
        );

        List<StudentModel> result = service.addStudents(list);
        assertEquals(6, result.size());
    }

    @Test
    void testUpdateStudent() {
        StudentModel updated = new StudentModel(1, "Updated", "Updated Desc", 80);

        StudentModel result = service.update(1, updated);

        assertNotNull(result);
        assertEquals("Updated", result.getName());
        assertEquals(80, result.getMarks());
    }

    @Test
    void testUpdateStudent_NotFound() {
        StudentModel updated = new StudentModel(10, "X", "Y", 10);
        StudentModel result = service.update(10, updated);
        assertNull(result);
    }

    @Test
    void testPartialUpdate() {
        StudentModel temp = new StudentModel();
        temp.setMarks(85);

        StudentModel result = service.partialUpdate(2, temp);

        assertNotNull(result);
        assertEquals(85, result.getMarks());
    }

    @Test
    void testDeleteStudent_Found() {
        StudentModel deleted = service.delete(1);
        assertNotNull(deleted);
        assertEquals(3, service.getAllStudents().size());
    }

    @Test
    void testDeleteStudent_NotFound() {
        StudentModel deleted = service.delete(99);
        assertNull(deleted);
    }

    @Test
    void testGetSortedNames() {
        List<StudentModel> sorted = service.getSortedNames();
        assertEquals("Gurchintan", sorted.get(0).getName());
    }

    @Test
    void testGetAverageMarks() {
        double avg = service.getAverageMarks();
        assertTrue(avg > 90);
    }
}
