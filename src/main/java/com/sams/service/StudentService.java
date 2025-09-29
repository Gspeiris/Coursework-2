package com.sams.service;

import com.sams.dto.StudentDTO;

import java.util.List;

public interface StudentService {
    boolean saveStudent(StudentDTO dto) throws Exception;

    boolean updateStudent(StudentDTO dto) throws Exception;

    boolean deleteStudent(Integer id) throws Exception;

    StudentDTO getStudent(Integer id) throws Exception;

    List<StudentDTO> getAllStudents() throws Exception;
}
