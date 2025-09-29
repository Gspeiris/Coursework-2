package com.sams.service;

import com.sams.dto.ClassScheduleDTO;

import java.util.List;

public interface ClassScheduleService {
    boolean saveClassSchedule(ClassScheduleDTO dto) throws Exception;

    boolean updateClassSchedule(ClassScheduleDTO dto) throws Exception;

    boolean deleteClassSchedule(Integer id) throws Exception;

    ClassScheduleDTO getClassSchedule(Integer id) throws Exception;

    List<ClassScheduleDTO> getAllClassSchedules() throws Exception;
}
