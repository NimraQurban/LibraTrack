package com.libratrack.repository;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.libratrack.model.Student;

public class CsvStudentRepository implements StudentRepository {

    private static final int CSV_FIELD_COUNT = 6;

    private final List<Student> students = new ArrayList<>();
    private final Path filePath;

    public CsvStudentRepository() {
        this(Paths.get("data", "students.csv"));
    }

    // Constructor for isolated testing
    public CsvStudentRepository(Path filePath) {
        this.filePath = filePath;
        loadStudents();
    }

    @Override
    public void addStudent(Student student) {
        students.add(student);
        saveStudents();
    }

    @Override
    public Optional<Student> findStudentById(String personId) {
        return students.stream()
                .filter(student ->
                        student.getPersonId().equals(personId))
                .findFirst();
    }

    @Override
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    @Override
    public void deleteStudent(String personId) {
        students.removeIf(student ->
                student.getPersonId().equals(personId));
        saveStudents();
    }

    private void saveStudents() {
        try {
            Files.createDirectories(filePath.getParent());

            List<String> lines = new ArrayList<>();

            for (Student student : students) {
                lines.add(
                        csv(student.getPersonId()) + ","
                        + csv(student.getName()) + ","
                        + csv(student.getEmail()) + ","
                        + csv(student.getPhone()) + ","
                        + csv(student.getRollNumber()) + ","
                        + csv(student.getDepartment())
                );
            }

            Files.write(filePath, lines, StandardCharsets.UTF_8);

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Unable to save students CSV file.", e);
        }
    }

    private void loadStudents() {
        if (!Files.exists(filePath)) {
            return;
        }

        try {
            for (String line : Files.readAllLines(
                    filePath, StandardCharsets.UTF_8)) {

                String[] data = line.split(
                        ",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);

                if (data.length != CSV_FIELD_COUNT) {
                    continue;
                }

                students.add(new Student(
                        uncsv(data[0]),
                        uncsv(data[1]),
                        uncsv(data[2]),
                        uncsv(data[3]),
                        uncsv(data[4]),
                        uncsv(data[5])
                ));
            }

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Unable to load students CSV file.", e);
        }
    }

    private String csv(String value) {
        String safeValue = value == null ? "" : value;
        return "\"" + safeValue.replace("\"", "\"\"") + "\"";
    }

    private String uncsv(String value) {
        if (value.startsWith("\"") && value.endsWith("\"")) {
            return value.substring(1, value.length() - 1)
                    .replace("\"\"", "\"");
        }
        return value;
    }
}
