package com.sams.dto;

import java.util.Date;

public class ClassScheduleDTO {
    private int id;
    private int subjectId;
    private Date date;

    public ClassScheduleDTO() {
    }

    public ClassScheduleDTO(int id, int subjectId, Date date) {
        this.id = id;
        this.subjectId = subjectId;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(int subjectId) {
        this.subjectId = subjectId;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }
}
