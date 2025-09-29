package com.sams.controller;

import com.sams.dto.CourseDTO;
import com.sams.dto.StudentDTO;
import com.sams.service.CourseService;
import com.sams.service.ServiceFactory;
import com.sams.service.ServiceTypes;
import com.sams.service.StudentService;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class ManageStudentsFormController {

    @FXML
    private TextField txtRegNumber;

    @FXML
    private TextField txtName;

    @FXML
    private ComboBox<CourseDTO> cmbCourse;

    @FXML
    private TextField txtContact;

    @FXML
    private TableView<StudentDTO> tblStudents;

    private final StudentService studentService = (StudentService) ServiceFactory.getInstance().getService(ServiceTypes.STUDENT);
    private final CourseService courseService = (CourseService) ServiceFactory.getInstance().getService(ServiceTypes.COURSE);

    public void initialize() {
        tblStudents.getColumns().get(0).setCellValueFactory(new PropertyValueFactory<>("id"));
        tblStudents.getColumns().get(1).setCellValueFactory(new PropertyValueFactory<>("registrationNumber"));
        tblStudents.getColumns().get(2).setCellValueFactory(new PropertyValueFactory<>("name"));
        tblStudents.getColumns().get(3).setCellValueFactory(new PropertyValueFactory<>("courseId"));
        tblStudents.getColumns().get(4).setCellValueFactory(new PropertyValueFactory<>("contact"));

        loadAllStudents();
        loadAllCourses();
    }

    private void loadAllStudents() {
        try {
            List<StudentDTO> allStudents = studentService.getAllStudents();
            tblStudents.setItems(FXCollections.observableArrayList(allStudents));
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

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        try {
            studentService.saveStudent(new StudentDTO(0, txtRegNumber.getText(), txtName.getText(), cmbCourse.getValue().getId(), txtContact.getText()));
            loadAllStudents();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {
        try {
            StudentDTO selectedItem = tblStudents.getSelectionModel().getSelectedItem();
            if (selectedItem != null) {
                selectedItem.setRegistrationNumber(txtRegNumber.getText());
                selectedItem.setName(txtName.getText());
                selectedItem.setCourseId(cmbCourse.getValue().getId());
                selectedItem.setContact(txtContact.getText());
                studentService.updateStudent(selectedItem);
                loadAllStudents();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        try {
            StudentDTO selectedItem = tblStudents.getSelectionModel().getSelectedItem();
            if (selectedItem != null) {
                studentService.deleteStudent(selectedItem.getId());
                loadAllStudents();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
