package com.libratrack.service;

import java.util.List;

import com.libratrack.exception.StudentNotFoundException;
import com.libratrack.exception.ValidationException;
import com.libratrack.model.Student;
import com.libratrack.repository.StudentRepository;

public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void addStudent(Student student) {
        if (student == null) {
            throw new ValidationException("Student cannot be empty.");
        }

        if (student.getPersonId() == null
                || student.getPersonId().isBlank()) {
            throw new ValidationException("Student ID is required.");
        }

        if (student.getName() == null || student.getName().isBlank()) {
            throw new ValidationException("Student name is required.");
        }

        studentRepository.addStudent(student);
    }

    public Student getStudentById(String personId) {
        return studentRepository.findStudentById(personId)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found: " + personId));
    }

    public List<Student> getAllStudents() {
        return studentRepository.getAllStudents();
    }

    public void deleteStudent(String personId) {
        getStudentById(personId);
        studentRepository.deleteStudent(personId);
    }
}