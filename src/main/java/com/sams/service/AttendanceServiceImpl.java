package com.sams.service;

import com.sams.dao.*;
import com.sams.dto.AttendanceDTO;
import com.sams.entity.Attendance;
import com.sams.entity.ClassSchedule;
import com.sams.entity.Student;

import java.util.List;
import java.util.stream.Collectors;

public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceDAO attendanceDAO = (AttendanceDAO) DAOFactory.getInstance().getDAO(DAOTypes.ATTENDANCE);
    private final StudentDAO studentDAO = (StudentDAO) DAOFactory.getInstance().getDAO(DAOTypes.STUDENT);
    private final ClassScheduleDAO classScheduleDAO = (ClassScheduleDAO) DAOFactory.getInstance().getDAO(DAOTypes.CLASS_SCHEDULE);

    @Override
    public boolean saveAttendance(AttendanceDTO dto) throws Exception {
        Student student = studentDAO.find(dto.getStudentId());
        ClassSchedule classSchedule = classScheduleDAO.find(dto.getClassScheduleId());
        return attendanceDAO.save(new Attendance(student, classSchedule, dto.isPresent()));
    }

    @Override
    public boolean updateAttendance(AttendanceDTO dto) throws Exception {
        Student student = studentDAO.find(dto.getStudentId());
        ClassSchedule classSchedule = classScheduleDAO.find(dto.getClassScheduleId());
        return attendanceDAO.update(new Attendance(student, classSchedule, dto.isPresent()));
    }

    @Override
    public boolean deleteAttendance(Integer id) throws Exception {
        return attendanceDAO.delete(id);
    }

    @Override
    public AttendanceDTO getAttendance(Integer id) throws Exception {
        Attendance attendance = attendanceDAO.find(id);
        if (attendance != null) {
            return new AttendanceDTO(attendance.getId(), attendance.getStudent().getId(), attendance.getClassSchedule().getId(), attendance.isPresent());
        }
        return null;
    }

    @Override
    public List<AttendanceDTO> getAllAttendances() throws Exception {
        return attendanceDAO.findAll().stream().map(attendance -> new AttendanceDTO(attendance.getId(), attendance.getStudent().getId(), attendance.getClassSchedule().getId(), attendance.isPresent())).collect(Collectors.toList());
    }
}
