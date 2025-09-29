package com.sams.controller;

import com.sams.dto.LecturerDTO;
import com.sams.service.LecturerService;
import com.sams.service.ServiceFactory;
import com.sams.service.ServiceTypes;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class ManageLecturersFormController {

    @FXML
    private TextField txtName;

    @FXML
    private TableView<LecturerDTO> tblLecturers;

    private final LecturerService lecturerService = (LecturerService) ServiceFactory.getInstance().getService(ServiceTypes.LECTURER);

    public void initialize() {
        tblLecturers.getColumns().get(0).setCellValueFactory(new PropertyValueFactory<>("id"));
        tblLecturers.getColumns().get(1).setCellValueFactory(new PropertyValueFactory<>("name"));
        loadAllLecturers();
    }

    private void loadAllLecturers() {
        try {
            List<LecturerDTO> allLecturers = lecturerService.getAllLecturers();
            tblLecturers.setItems(FXCollections.observableArrayList(allLecturers));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        try {
            lecturerService.saveLecturer(new LecturerDTO(0, txtName.getText()));
            loadAllLecturers();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {
        try {
            LecturerDTO selectedItem = tblLecturers.getSelectionModel().getSelectedItem();
            if (selectedItem != null) {
                selectedItem.setName(txtName.getText());
                lecturerService.updateLecturer(selectedItem);
                loadAllLecturers();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        try {
            LecturerDTO selectedItem = tblLecturers.getSelectionModel().getSelectedItem();
            if (selectedItem != null) {
                lecturerService.deleteLecturer(selectedItem.getId());
                loadAllLecturers();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
