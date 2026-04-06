package com.project.demo.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.project.demo.model.Student;

@Service
public class StudentService {

    // In-memory list as fake database (no DB setup needed)
    private List<Student> students = new ArrayList<>(Arrays.asList(
        new Student(1, "Ravi Sharma",  "ravi@gmail.com",  "Java"),
        new Student(2, "Priya Patel",  "priya@gmail.com", "Python"),
        new Student(3, "Amit Verma",   "amit@gmail.com",  "Web Dev")
    ));

    // GET all students
    public List<Student> getAll() {
        return students;
    }

    // GET student by ID
    public Optional<Student> getById(int id) {
        return students.stream()
                .filter(s -> s.getId() == id)
                .findFirst();
    }

    // GET students by course
    public List<Student> getByCourse(String course) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getCourse().equalsIgnoreCase(course)) {
                result.add(s);
            }
        }
        return result;
    }

    // SEARCH students by name
    public List<Student> searchByName(String name) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(s);
            }
        }
        return result;
    }

    // GET total count of students
    public long getTotalCount() {
        return students.size();
    }

    // POST — add new student
    public Student add(Student student) {
        students.add(student);
        return student;
    }

    // PUT — update existing student
    public Optional<Student> update(int id, Student updatedStudent) {
        for (Student s : students) {
            if (s.getId() == id) {
                s.setName(updatedStudent.getName());
                s.setEmail(updatedStudent.getEmail());
                s.setCourse(updatedStudent.getCourse());
                return Optional.of(s);
            }
        }
        return Optional.empty();  // student not found
    }

    // DELETE — remove student by ID
    public boolean delete(int id) {
        return students.removeIf(s -> s.getId() == id);
    }
}