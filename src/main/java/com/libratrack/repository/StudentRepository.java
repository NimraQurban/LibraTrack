package com.libratrack.repository;

import java.util.List;
import java.util.Optional;

import com.libratrack.model.Student;

public interface StudentRepository {

    void addStudent(Student student);

    Optional<Student> findStudentById(String personId);

    List<Student> getAllStudents();

    void deleteStudent(String personId);
}