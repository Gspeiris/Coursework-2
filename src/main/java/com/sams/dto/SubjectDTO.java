package com.sams.dto;

public class SubjectDTO {
    private int id;
    private String name;
    private int courseId;
    private int lecturerId;

    public SubjectDTO() {
    }

    public SubjectDTO(int id, String name, int courseId, int lecturerId) {
        this.id = id;
        this.name = name;
        this.courseId = courseId;
        this.lecturerId = lecturerId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public int getLecturerId() {
        return lecturerId;
    }

    public void setLecturerId(int lecturerId) {
        this.lecturerId = lecturerId;
    }
}
