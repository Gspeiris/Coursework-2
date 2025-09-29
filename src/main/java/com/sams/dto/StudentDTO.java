package com.sams.dto;

public class StudentDTO {
    private int id;
    private String registrationNumber;
    private String name;
    private int courseId;
    private String contact;

    public StudentDTO() {
    }

    public StudentDTO(int id, String registrationNumber, String name, int courseId, String contact) {
        this.id = id;
        this.registrationNumber = registrationNumber;
        this.name = name;
        this.courseId = courseId;
        this.contact = contact;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }
}
