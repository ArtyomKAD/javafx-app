package com.artyom;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    private TextField emailInput;

    @FXML
    private Button loginButton;

    @FXML
    private PasswordField passwordInput;

    @FXML
    void onLoginButton(ActionEvent event) {
        
    }

    @FXML
    void onRegistrationPage(ActionEvent event) throws IOException {
        App.setRoot("registration");
    }

}
