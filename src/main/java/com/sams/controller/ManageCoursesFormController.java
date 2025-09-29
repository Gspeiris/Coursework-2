package com.sams.controller;

import com.sams.dto.CourseDTO;
import com.sams.service.CourseService;
import com.sams.service.ServiceFactory;
import com.sams.service.ServiceTypes;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class ManageCoursesFormController {

    @FXML
    private TextField txtName;

    @FXML
    private TableView<CourseDTO> tblCourses;

    private final CourseService courseService = (CourseService) ServiceFactory.getInstance().getService(ServiceTypes.COURSE);

    public void initialize() {
        tblCourses.getColumns().get(0).setCellValueFactory(new PropertyValueFactory<>("id"));
        tblCourses.getColumns().get(1).setCellValueFactory(new PropertyValueFactory<>("name"));
        loadAllCourses();
    }

    private void loadAllCourses() {
        try {
            List<CourseDTO> allCourses = courseService.getAllCourses();
            tblCourses.setItems(FXCollections.observableArrayList(allCourses));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        try {
            courseService.saveCourse(new CourseDTO(0, txtName.getText()));
            loadAllCourses();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {
        try {
            CourseDTO selectedItem = tblCourses.getSelectionModel().getSelectedItem();
            if (selectedItem != null) {
                selectedItem.setName(txtName.getText());
                courseService.updateCourse(selectedItem);
                loadAllCourses();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        try {
            CourseDTO selectedItem = tblCourses.getSelectionModel().getSelectedItem();
            if (selectedItem != null) {
                courseService.deleteCourse(selectedItem.getId());
                loadAllCourses();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
