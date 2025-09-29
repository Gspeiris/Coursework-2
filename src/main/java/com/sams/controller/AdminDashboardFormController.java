package com.sams.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class AdminDashboardFormController {

    public void btnManageCoursesOnAction(ActionEvent actionEvent) throws IOException {
        loadForm("/com/sams/view/ManageCoursesForm.fxml", "Manage Courses");
    }

    public void btnManageStudentsOnAction(ActionEvent actionEvent) throws IOException {
        loadForm("/com/sams/view/ManageStudentsForm.fxml", "Manage Students");
    }

    public void btnManageLecturersOnAction(ActionEvent actionEvent) throws IOException {
        loadForm("/com/sams/view/ManageLecturersForm.fxml", "Manage Lecturers");
    }

    public void btnManageSubjectsOnAction(ActionEvent actionEvent) throws IOException {
        loadForm("/com/sams/view/ManageSubjectsForm.fxml", "Manage Subjects");
    }

    public void btnClassSchedulingOnAction(ActionEvent actionEvent) throws IOException {
        loadForm("/com/sams/view/ClassSchedulingForm.fxml", "Class Scheduling");
    }

    public void btnViewReportsOnAction(ActionEvent actionEvent) throws IOException {
        loadForm("/com/sams/view/ViewReportsForm.fxml", "View Reports");
    }

    private void loadForm(String fxmlPath, String title) throws IOException {
        Stage stage = new Stage();
        Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
        stage.setScene(new Scene(root));
        stage.setTitle(title);
        stage.show();
    }
}
