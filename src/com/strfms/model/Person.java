package com.strfms.model;

import java.io.Serializable;

public abstract class Person implements Serializable {
    private String id;
    private String name;
    private String contactNo;

    public Person(String id, String name, String contactNo) {
        this.id = id;
        this.name = name;
        this.contactNo = contactNo;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getContactNo() { return contactNo; }
    public void setContactNo(String contactNo) { this.contactNo = contactNo; }

    public abstract String getRoleDetails();

    @Override
    public String toString() {
        return id + " - " + name + " (" + contactNo + ")";
    }
}