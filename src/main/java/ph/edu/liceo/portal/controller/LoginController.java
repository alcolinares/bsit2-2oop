package ph.edu.liceo.portal.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import ph.edu.liceo.portal.MainApp;
import ph.edu.liceo.portal.model.Student;

public class LoginController {

    @FXML
    private TextField txtStudentNo;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Label lblError;

    @FXML
    private void handleLogin() {
        String studentNo = txtStudentNo.getText().trim();
        String password = txtPassword.getText().trim();

        if (studentNo.isEmpty() || password.isEmpty()) {
            lblError.setText("Please enter both student number and password.");
            return;
        }

        Student student = MainApp.getDirectory().login(studentNo, password);

        if (student != null) {
            lblError.setText("");
            MainApp.showProfile(student);
        } else {
            lblError.setText("Invalid student number or password.");
        }
    }
}