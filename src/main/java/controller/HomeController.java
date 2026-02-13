package controller;

import com.jfoenix.controls.JFXTextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class HomeController {

    @FXML
    private Button btnLogin;

    @FXML
    private JFXTextField txtEmail;

    @FXML
    private JFXTextField txtPassword;
    @FXML
    private Label lableLoginToContinue;
    @FXML
    void btnLoginOnAction(ActionEvent event) {

    }

}
