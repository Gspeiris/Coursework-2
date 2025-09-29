package com.sams.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class LecturerDashboardFormController {

    public void btnMarkAttendanceOnAction(ActionEvent actionEvent) throws IOException {
        loadForm("/com/sams/view/MarkAttendanceForm.fxml", "Mark Attendance");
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
