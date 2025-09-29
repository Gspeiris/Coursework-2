package com.sams.service;

import com.sams.dto.LecturerDTO;

import java.util.List;

public interface LecturerService {
    boolean saveLecturer(LecturerDTO dto) throws Exception;

    boolean updateLecturer(LecturerDTO dto) throws Exception;

    boolean deleteLecturer(Integer id) throws Exception;

    LecturerDTO getLecturer(Integer id) throws Exception;

    List<LecturerDTO> getAllLecturers() throws Exception;
}
