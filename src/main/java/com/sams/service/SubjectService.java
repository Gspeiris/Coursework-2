package com.sams.service;

import com.sams.dto.SubjectDTO;

import java.util.List;

public interface SubjectService {
    boolean saveSubject(SubjectDTO dto) throws Exception;

    boolean updateSubject(SubjectDTO dto) throws Exception;

    boolean deleteSubject(Integer id) throws Exception;

    SubjectDTO getSubject(Integer id) throws Exception;

    List<SubjectDTO> getAllSubjects() throws Exception;
}
