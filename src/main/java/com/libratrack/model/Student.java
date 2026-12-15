
package com.libratrack.model;

public class Student extends Person {

    private String rollNumber;
    private String department;

    public Student(String personId, String name, String email,
                   String phone, String rollNumber,
                   String department) {
        super(personId, name, email, phone);
        this.rollNumber = rollNumber;
        this.department = department;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public String getDepartment() {
        return department;
    }
}
