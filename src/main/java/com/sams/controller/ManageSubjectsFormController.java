package com.sams.controller;

import com.sams.dto.CourseDTO;
import com.sams.dto.LecturerDTO;
import com.sams.dto.SubjectDTO;
import com.sams.service.*;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class ManageSubjectsFormController {

    @FXML
    private TextField txtName;

    @FXML
    private ComboBox<CourseDTO> cmbCourse;

    @FXML
    private ComboBox<LecturerDTO> cmbLecturer;

    @FXML
    private TableView<SubjectDTO> tblSubjects;

    private final SubjectService subjectService = (SubjectService) ServiceFactory.getInstance().getService(ServiceTypes.SUBJECT);
    private final CourseService courseService = (CourseService) ServiceFactory.getInstance().getService(ServiceTypes.COURSE);
    private final LecturerService lecturerService = (LecturerService) ServiceFactory.getInstance().getService(ServiceTypes.LECTURER);

    public void initialize() {
        tblSubjects.getColumns().get(0).setCellValueFactory(new PropertyValueFactory<>("id"));
        tblSubjects.getColumns().get(1).setCellValueFactory(new PropertyValueFactory<>("name"));
        tblSubjects.getColumns().get(2).setCellValueFactory(new PropertyValueFactory<>("courseId"));
        tblSubjects.getColumns().get(3).setCellValueFactory(new PropertyValueFactory<>("lecturerId"));

        loadAllSubjects();
        loadAllCourses();
        loadAllLecturers();
    }

    private void loadAllSubjects() {
        try {
            List<SubjectDTO> allSubjects = subjectService.getAllSubjects();
            tblSubjects.setItems(FXCollections.observableArrayList(allSubjects));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadAllCourses() {
        try {
            List<CourseDTO> allCourses = courseService.getAllCourses();
            cmbCourse.setItems(FXCollections.observableArrayList(allCourses));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadAllLecturers() {
        try {
            List<LecturerDTO> allLecturers = lecturerService.getAllLecturers();
            cmbLecturer.setItems(FXCollections.observableArrayList(allLecturers));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        try {
            subjectService.saveSubject(new SubjectDTO(0, txtName.getText(), cmbCourse.getValue().getId(), cmbLecturer.getValue().getId()));
            loadAllSubjects();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {
        try {
            SubjectDTO selectedItem = tblSubjects.getSelectionModel().getSelectedItem();
            if (selectedItem != null) {
                selectedItem.setName(txtName.getText());
                selectedItem.setCourseId(cmbCourse.getValue().getId());
                selectedItem.setLecturerId(cmbLecturer.getValue().getId());
                subjectService.updateSubject(selectedItem);
                loadAllSubjects();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        try {
            SubjectDTO selectedItem = tblSubjects.getSelectionModel().getSelectedItem();
            if (selectedItem != null) {
                subjectService.deleteSubject(selectedItem.getId());
                loadAllSubjects();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
