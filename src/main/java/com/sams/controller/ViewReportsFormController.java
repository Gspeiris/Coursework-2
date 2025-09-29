package com.sams.controller;

import com.sams.dto.AttendanceDTO;
import com.sams.service.AttendanceService;
import com.sams.service.ServiceFactory;
import com.sams.service.ServiceTypes;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class ViewReportsFormController {

    @FXML
    private ComboBox<String> cmbFilter;

    @FXML
    private TextField txtFilterValue;

    @FXML
    private TableView<AttendanceDTO> tblReport;

    private final AttendanceService attendanceService = (AttendanceService) ServiceFactory.getInstance().getService(ServiceTypes.ATTENDANCE);

    public void initialize() {
        tblReport.getColumns().get(0).setCellValueFactory(new PropertyValueFactory<>("studentId"));
        tblReport.getColumns().get(1).setCellValueFactory(new PropertyValueFactory<>("studentName")); // This needs to be fixed
        tblReport.getColumns().get(2).setCellValueFactory(new PropertyValueFactory<>("subjectName")); // This needs to be fixed
        tblReport.getColumns().get(3).setCellValueFactory(new PropertyValueFactory<>("date")); // This needs to be fixed
        tblReport.getColumns().get(4).setCellValueFactory(new PropertyValueFactory<>("present"));

        cmbFilter.setItems(FXCollections.observableArrayList("Student", "Subject", "Date Range"));
    }

    @FXML
    void btnSearchOnAction(ActionEvent event) {
        try {
            String filter = cmbFilter.getValue();
            String value = txtFilterValue.getText();

            // This is a simplified version. In a real application, you would have more complex filtering logic.
            List<AttendanceDTO> allAttendances = attendanceService.getAllAttendances();
            tblReport.setItems(FXCollections.observableArrayList(allAttendances));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
