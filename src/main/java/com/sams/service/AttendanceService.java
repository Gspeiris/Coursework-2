package com.sams.service;

import com.sams.dto.AttendanceDTO;

import java.util.List;

public interface AttendanceService {
    boolean saveAttendance(AttendanceDTO dto) throws Exception;

    boolean updateAttendance(AttendanceDTO dto) throws Exception;

    boolean deleteAttendance(Integer id) throws Exception;

    AttendanceDTO getAttendance(Integer id) throws Exception;

    List<AttendanceDTO> getAllAttendances() throws Exception;
}
