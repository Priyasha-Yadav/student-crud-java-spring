package com.project.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.project.demo.model.Student;
import com.project.demo.service.StudentService;


@RestController
@RequestMapping("/api/students")   // Base URL
public class StudentController {

    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // ================================================
    // 1. GET ALL STUDENTS
    // URL : GET /api/students
    // ================================================
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentService.getAll();
        return ResponseEntity.ok(students);
    }

    // ================================================
    // 2. GET STUDENTS BY COURSE (Query Param)
    // URL : GET /api/students/search?course=Java
    // ================================================
    @GetMapping("/search")
    public ResponseEntity<List<Student>> getStudentsByCourse(
            @RequestParam String course) {

        List<Student> students = studentService.getByCourse(course);
        return ResponseEntity.ok(students);
    }

    // ================================================
    // 3. SEARCH STUDENTS BY NAME
    // URL : GET /api/students/searchByName?name=John
    // ================================================
    @GetMapping("/searchByName")
    public ResponseEntity<List<Student>> searchByName(
            @RequestParam String name) {

        List<Student> students = studentService.searchByName(name);
        return ResponseEntity.ok(students);
    }

    // ================================================
    // 4. GET TOTAL STUDENT COUNT
    // URL : GET /api/students/count
    // ================================================
    @GetMapping("/count")
    public ResponseEntity<String> getCount() {
        long count = studentService.getTotalCount();
        return ResponseEntity.ok("Total Students in database: " + count);
    }

    // ================================================
    // 5. ADD NEW STUDENT
    // URL : POST /api/students
    // ================================================
    @PostMapping
    public ResponseEntity<Student> addStudent(@RequestBody Student student) {
        Student added = studentService.add(student);
        return ResponseEntity.status(201).body(added);
    }

    // ================================================
    // 6. GET STUDENT BY ID
    // URL : GET /api/students/{id}
    // ================================================
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable int id) {
        Optional<Student> student = studentService.getById(id);

        if (student.isPresent()) {
            return ResponseEntity.ok(student.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // ================================================
    // 7. UPDATE STUDENT
    // URL : PUT /api/students/{id}
    // ================================================
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable int id,
            @RequestBody Student updatedStudent) {

        Optional<Student> result = studentService.update(id, updatedStudent);

        if (result.isPresent()) {
            return ResponseEntity.ok(result.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // ================================================
    // 8. DELETE STUDENT
    // URL : DELETE /api/students/{id}
    // ================================================
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable int id) {
        boolean deleted = studentService.delete(id);

        if (deleted) {
            return ResponseEntity.ok("Student deleted successfully!");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}