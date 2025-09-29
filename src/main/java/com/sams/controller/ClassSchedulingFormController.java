package com.sams.controller;

import com.sams.dto.ClassScheduleDTO;
import com.sams.dto.SubjectDTO;
import com.sams.service.ClassScheduleService;
import com.sams.service.ServiceFactory;
import com.sams.service.ServiceTypes;
import com.sams.service.SubjectService;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.ZoneId;
import java.util.Date;
import java.util.List;

public class ClassSchedulingFormController {

    @FXML
    private ComboBox<SubjectDTO> cmbSubject;

    @FXML
    private DatePicker dpDate;

    @FXML
    private TableView<ClassScheduleDTO> tblClassSchedules;

    private final ClassScheduleService classScheduleService = (ClassScheduleService) ServiceFactory.getInstance().getService(ServiceTypes.CLASS_SCHEDULE);
    private final SubjectService subjectService = (SubjectService) ServiceFactory.getInstance().getService(ServiceTypes.SUBJECT);

    public void initialize() {
        tblClassSchedules.getColumns().get(0).setCellValueFactory(new PropertyValueFactory<>("id"));
        tblClassSchedules.getColumns().get(1).setCellValueFactory(new PropertyValueFactory<>("subjectId"));
        tblClassSchedules.getColumns().get(2).setCellValueFactory(new PropertyValueFactory<>("date"));

        loadAllClassSchedules();
        loadAllSubjects();
    }

    private void loadAllClassSchedules() {
        try {
            List<ClassScheduleDTO> allClassSchedules = classScheduleService.getAllClassSchedules();
            tblClassSchedules.setItems(FXCollections.observableArrayList(allClassSchedules));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadAllSubjects() {
        try {
            List<SubjectDTO> allSubjects = subjectService.getAllSubjects();
            cmbSubject.setItems(FXCollections.observableArrayList(allSubjects));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        try {
            Date date = Date.from(dpDate.getValue().atStartOfDay(ZoneId.systemDefault()).toInstant());
            classScheduleService.saveClassSchedule(new ClassScheduleDTO(0, cmbSubject.getValue().getId(), date));
            loadAllClassSchedules();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {
        try {
            ClassScheduleDTO selectedItem = tblClassSchedules.getSelectionModel().getSelectedItem();
            if (selectedItem != null) {
                Date date = Date.from(dpDate.getValue().atStartOfDay(ZoneId.systemDefault()).toInstant());
                selectedItem.setSubjectId(cmbSubject.getValue().getId());
                selectedItem.setDate(date);
                classScheduleService.updateClassSchedule(selectedItem);
                loadAllClassSchedules();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        try {
            ClassScheduleDTO selectedItem = tblClassSchedules.getSelectionModel().getSelectedItem();
            if (selectedItem != null) {
                classScheduleService.deleteClassSchedule(selectedItem.getId());
                loadAllClassSchedules();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
