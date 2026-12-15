
package com.libratrack.model;

public class Staff extends Person {

    private String staffId;
    private String department;

    public Staff(String personId, String name, String email,
                 String phone, String staffId,
                 String department) {
        super(personId, name, email, phone);
        this.staffId = staffId;
        this.department = department;
    }

    public String getStaffId() {
        return staffId;
    }

    public String getDepartment() {
        return department;
    }
}
