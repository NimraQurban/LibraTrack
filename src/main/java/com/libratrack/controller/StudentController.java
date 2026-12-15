package com.libratrack.controller;

import java.util.List;

import com.libratrack.model.Student;
import com.libratrack.service.StudentService;

public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    public void addStudent(Student student) {
        studentService.addStudent(student);
    }

    public Student searchStudent(String personId) {
        return studentService.getStudentById(personId);
    }

    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    public void deleteStudent(String personId) {
        studentService.deleteStudent(personId);
    }
}