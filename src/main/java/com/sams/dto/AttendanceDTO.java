package com.sams.dto;

public class AttendanceDTO {
    private int id;
    private int studentId;
    private int classScheduleId;
    private boolean isPresent;

    public AttendanceDTO() {
    }

    public AttendanceDTO(int id, int studentId, int classScheduleId, boolean isPresent) {
        this.id = id;
        this.studentId = studentId;
        this.classScheduleId = classScheduleId;
        this.isPresent = isPresent;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getClassScheduleId() {
        return classScheduleId;
    }

    public void setClassScheduleId(int classScheduleId) {
        this.classScheduleId = classScheduleId;
    }

    public boolean isPresent() {
        return isPresent;
    }

    public void setPresent(boolean present) {
        isPresent = present;
    }
}
