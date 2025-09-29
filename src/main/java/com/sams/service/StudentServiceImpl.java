package com.sams.service;

import com.sams.dao.CourseDAO;
import com.sams.dao.DAOFactory;
import com.sams.dao.DAOTypes;
import com.sams.dao.StudentDAO;
import com.sams.dto.StudentDTO;
import com.sams.entity.Course;
import com.sams.entity.Student;

import java.util.List;
import java.util.stream.Collectors;

public class StudentServiceImpl implements StudentService {

    private final StudentDAO studentDAO = (StudentDAO) DAOFactory.getInstance().getDAO(DAOTypes.STUDENT);
    private final CourseDAO courseDAO = (CourseDAO) DAOFactory.getInstance().getDAO(DAOTypes.COURSE);

    @Override
    public boolean saveStudent(StudentDTO dto) throws Exception {
        Course course = courseDAO.find(dto.getCourseId());
        return studentDAO.save(new Student(dto.getRegistrationNumber(), dto.getName(), course, dto.getContact()));
    }

    @Override
    public boolean updateStudent(StudentDTO dto) throws Exception {
        Course course = courseDAO.find(dto.getCourseId());
        return studentDAO.update(new Student(dto.getRegistrationNumber(), dto.getName(), course, dto.getContact()));
    }

    @Override
    public boolean deleteStudent(Integer id) throws Exception {
        return studentDAO.delete(id);
    }

    @Override
    public StudentDTO getStudent(Integer id) throws Exception {
        Student student = studentDAO.find(id);
        if (student != null) {
            return new StudentDTO(student.getId(), student.getRegistrationNumber(), student.getName(), student.getCourse().getId(), student.getContact());
        }
        return null;
    }

    @Override
    public List<StudentDTO> getAllStudents() throws Exception {
        return studentDAO.findAll().stream().map(student -> new StudentDTO(student.getId(), student.getRegistrationNumber(), student.getName(), student.getCourse().getId(), student.getContact())).collect(Collectors.toList());
    }
}
