package ph.edu.liceo.portal.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import ph.edu.liceo.portal.MainApp;
import ph.edu.liceo.portal.model.Student;

public class ProfileController {

    @FXML
    private Label lblStudentNo;

    @FXML
    private Label lblFullName;

    @FXML
    private Label lblCourse;

    @FXML
    private Label lblYearLevel;

    @FXML
    private Label lblEmail;

    public void setStudent(Student student) {
        if (student != null) {
            lblStudentNo.setText(student.getStudentNo());
            lblFullName.setText(student.getFullName());
            lblCourse.setText(student.getCourse());
            lblYearLevel.setText(String.valueOf(student.getYearLevel()));
            lblEmail.setText(student.getEmail());
        }
    }

    @FXML
    private void handleLogout() {
        MainApp.showLogin();
    }
}