
package com.libratrack.model;

public class Faculty extends Person {

    private String employeeId;
    private String designation;

    public Faculty(String personId, String name, String email,
                   String phone, String employeeId,
                   String designation) {
        super(personId, name, email, phone);
        this.employeeId = employeeId;
        this.designation = designation;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getDesignation() {
        return designation;
    }
}
