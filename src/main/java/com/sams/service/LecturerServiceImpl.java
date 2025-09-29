package com.sams.service;

import com.sams.dao.DAOFactory;
import com.sams.dao.DAOTypes;
import com.sams.dao.LecturerDAO;
import com.sams.dto.LecturerDTO;
import com.sams.entity.Lecturer;

import java.util.List;
import java.util.stream.Collectors;

public class LecturerServiceImpl implements LecturerService {

    private final LecturerDAO lecturerDAO = (LecturerDAO) DAOFactory.getInstance().getDAO(DAOTypes.LECTURER);

    @Override
    public boolean saveLecturer(LecturerDTO dto) throws Exception {
        return lecturerDAO.save(new Lecturer(dto.getName()));
    }

    @Override
    public boolean updateLecturer(LecturerDTO dto) throws Exception {
        return lecturerDAO.update(new Lecturer(dto.getName()));
    }

    @Override
    public boolean deleteLecturer(Integer id) throws Exception {
        return lecturerDAO.delete(id);
    }

    @Override
    public LecturerDTO getLecturer(Integer id) throws Exception {
        Lecturer lecturer = lecturerDAO.find(id);
        if (lecturer != null) {
            return new LecturerDTO(lecturer.getId(), lecturer.getName());
        }
        return null;
    }

    @Override
    public List<LecturerDTO> getAllLecturers() throws Exception {
        return lecturerDAO.findAll().stream().map(lecturer -> new LecturerDTO(lecturer.getId(), lecturer.getName())).collect(Collectors.toList());
    }
}
