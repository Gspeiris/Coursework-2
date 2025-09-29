package com.sams.controller;

import com.sams.dto.AttendanceDTO;
import com.sams.dto.ClassScheduleDTO;
import com.sams.dto.StudentDTO;
import com.sams.service.*;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;
import java.util.List;

public class MarkAttendanceFormController {

    @FXML
    private ComboBox<ClassScheduleDTO> cmbClassSchedule;

    @FXML
    private TableView<StudentDTO> tblStudents;

    @FXML
    private TableColumn<StudentDTO, Boolean> colPresent;

    private final AttendanceService attendanceService = (AttendanceService) ServiceFactory.getInstance().getService(ServiceTypes.ATTENDANCE);
    private final ClassScheduleService classScheduleService = (ClassScheduleService) ServiceFactory.getInstance().getService(ServiceTypes.CLASS_SCHEDULE);
    private final StudentService studentService = (StudentService) ServiceFactory.getInstance().getService(ServiceTypes.STUDENT);

    public void initialize() {
        tblStudents.getColumns().get(0).setCellValueFactory(new PropertyValueFactory<>("id"));
        tblStudents.getColumns().get(1).setCellValueFactory(new PropertyValueFactory<>("name"));
        colPresent.setCellValueFactory(new PropertyValueFactory<>("present"));

        loadAllClassSchedules();

        cmbClassSchedule.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                loadStudentsForClass(newValue);
            }
        });
    }

    private void loadAllClassSchedules() {
        try {
            List<ClassScheduleDTO> allClassSchedules = classScheduleService.getAllClassSchedules();
            cmbClassSchedule.setItems(FXCollections.observableArrayList(allClassSchedules));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadStudentsForClass(ClassScheduleDTO classSchedule) {
        try {
            // This is a simplified version. In a real application, you would get students based on the course of the subject in the class schedule.
            List<StudentDTO> allStudents = studentService.getAllStudents();
            tblStudents.setItems(FXCollections.observableArrayList(allStudents));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        try {
            ClassScheduleDTO selectedClass = cmbClassSchedule.getValue();
            if (selectedClass != null) {
                List<AttendanceDTO> attendances = new ArrayList<>();
                for (StudentDTO student : tblStudents.getItems()) {
                    CheckBox chkPresent = (CheckBox) colPresent.getCellData(student);
                    attendances.add(new AttendanceDTO(0, student.getId(), selectedClass.getId(), chkPresent.isSelected()));
                }

                for (AttendanceDTO attendance : attendances) {
                    attendanceService.saveAttendance(attendance);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
