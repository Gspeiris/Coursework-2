package com.sams.service;

import com.sams.dto.CourseDTO;

import java.util.List;

public interface CourseService {
    boolean saveCourse(CourseDTO dto) throws Exception;

    boolean updateCourse(CourseDTO dto) throws Exception;

    boolean deleteCourse(Integer id) throws Exception;

    CourseDTO getCourse(Integer id) throws Exception;

    List<CourseDTO> getAllCourses() throws Exception;
}
