package com.sams.service;

import com.sams.dao.ClassScheduleDAO;
import com.sams.dao.DAOFactory;
import com.sams.dao.DAOTypes;
import com.sams.dao.SubjectDAO;
import com.sams.dto.ClassScheduleDTO;
import com.sams.entity.ClassSchedule;
import com.sams.entity.Subject;

import java.util.List;
import java.util.stream.Collectors;

public class ClassScheduleServiceImpl implements ClassScheduleService {

    private final ClassScheduleDAO classScheduleDAO = (ClassScheduleDAO) DAOFactory.getInstance().getDAO(DAOTypes.CLASS_SCHEDULE);
    private final SubjectDAO subjectDAO = (SubjectDAO) DAOFactory.getInstance().getDAO(DAOTypes.SUBJECT);

    @Override
    public boolean saveClassSchedule(ClassScheduleDTO dto) throws Exception {
        Subject subject = subjectDAO.find(dto.getSubjectId());
        return classScheduleDAO.save(new ClassSchedule(subject, dto.getDate()));
    }

    @Override
    public boolean updateClassSchedule(ClassScheduleDTO dto) throws Exception {
        Subject subject = subjectDAO.find(dto.getSubjectId());
        return classScheduleDAO.update(new ClassSchedule(subject, dto.getDate()));
    }

    @Override
    public boolean deleteClassSchedule(Integer id) throws Exception {
        return classScheduleDAO.delete(id);
    }

    @Override
    public ClassScheduleDTO getClassSchedule(Integer id) throws Exception {
        ClassSchedule classSchedule = classScheduleDAO.find(id);
        if (classSchedule != null) {
            return new ClassScheduleDTO(classSchedule.getId(), classSchedule.getSubject().getId(), classSchedule.getDate());
        }
        return null;
    }

    @Override
    public List<ClassScheduleDTO> getAllClassSchedules() throws Exception {
        return classScheduleDAO.findAll().stream().map(classSchedule -> new ClassScheduleDTO(classSchedule.getId(), classSchedule.getSubject().getId(), classSchedule.getDate())).collect(Collectors.toList());
    }
}
