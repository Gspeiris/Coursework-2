package com.sams.service;

import com.sams.dao.CourseDAO;
import com.sams.dao.DAOFactory;
import com.sams.dao.DAOTypes;
import com.sams.dto.CourseDTO;
import com.sams.entity.Course;

import java.util.List;
import java.util.stream.Collectors;

public class CourseServiceImpl implements CourseService {

    private final CourseDAO courseDAO = (CourseDAO) DAOFactory.getInstance().getDAO(DAOTypes.COURSE);

    @Override
    public boolean saveCourse(CourseDTO dto) throws Exception {
        return courseDAO.save(new Course(dto.getName()));
    }

    @Override
    public boolean updateCourse(CourseDTO dto) throws Exception {
        return courseDAO.update(new Course(dto.getName()));
    }

    @Override
    public boolean deleteCourse(Integer id) throws Exception {
        return courseDAO.delete(id);
    }

    @Override
    public CourseDTO getCourse(Integer id) throws Exception {
        Course course = courseDAO.find(id);
        if (course != null) {
            return new CourseDTO(course.getId(), course.getName());
        }
        return null;
    }

    @Override
    public List<CourseDTO> getAllCourses() throws Exception {
        return courseDAO.findAll().stream().map(course -> new CourseDTO(course.getId(), course.getName())).collect(Collectors.toList());
    }
}
