package com.sams.service;

import com.sams.dao.*;
import com.sams.dto.SubjectDTO;
import com.sams.entity.Course;
import com.sams.entity.Lecturer;
import com.sams.entity.Subject;

import java.util.List;
import java.util.stream.Collectors;

public class SubjectServiceImpl implements SubjectService {

    private final SubjectDAO subjectDAO = (SubjectDAO) DAOFactory.getInstance().getDAO(DAOTypes.SUBJECT);
    private final CourseDAO courseDAO = (CourseDAO) DAO.getInstance().getDAO(DAOTypes.COURSE);
    private final LecturerDAO lecturerDAO = (LecturerDAO) DAOFactory.getInstance().getDAO(DAOTypes.LECTURER);

    @Override
    public boolean saveSubject(SubjectDTO dto) throws Exception {
        Course course = courseDAO.find(dto.getCourseId());
        Lecturer lecturer = lecturerDAO.find(dto.getLecturerId());
        return subjectDAO.save(new Subject(dto.getName(), course, lecturer));
    }

    @Override
    public boolean updateSubject(SubjectDTO dto) throws Exception {
        Course course = courseDAO.find(dto.getCourseId());
        Lecturer lecturer = lecturerDAO.find(dto.getLecturerId());
        return subjectDAO.update(new Subject(dto.getName(), course, lecturer));
    }

    @Override
    public boolean deleteSubject(Integer id) throws Exception {
        return subjectDAO.delete(id);
    }

    @Override
    public SubjectDTO getSubject(Integer id) throws Exception {
        Subject subject = subjectDAO.find(id);
        if (subject != null) {
            return new SubjectDTO(subject.getId(), subject.getName(), subject.getCourse().getId(), subject.getLecturer().getId());
        }
        return null;
    }

    @Override
    public List<SubjectDTO> getAllSubjects() throws Exception {
        return subjectDAO.findAll().stream().map(subject -> new SubjectDTO(subject.getId(), subject.getName(), subject.getCourse().getId(), subject.getLecturer().getId())).collect(Collectors.toList());
    }
}
