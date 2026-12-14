package com.artyom;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.mindrot.jbcrypt.BCrypt;

import com.artyom.db.DatabaseConnection;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class RegistrationController {

    @FXML
    private TextField emailInput;

    @FXML
    private TextField nameInput;

    @FXML
    private PasswordField passwordInput;

    @FXML
    private Button registrationButton;

    @FXML
    private PasswordField repeatPasswordInput;

    @FXML
    void onLoginPage(ActionEvent event) throws IOException {
        App.setRoot("login");
    }

    @FXML
    void onRegistrationButton(ActionEvent event) throws SQLException, IOException {
        String email = emailInput.getText();
        String name = nameInput.getText();
        String password = passwordInput.getText();
        String repeatPassword = repeatPasswordInput.getText();

        if (email == null || !email.contains("@")) {
            System.out.println("Недействильный email");
            return;
        }

        if (!password.equals(repeatPassword)) {
            System.out.println("Пароли не совпадают");
            return;
        }

        if (name.isEmpty()) {
            System.out.println("Имя пусто");
            return;
        }

        if (password.length() < 4) {
            System.out.println("Пароль должен содержать минимум 4 символов");
            return;
        }

        String sql = """
                    INSERT INTO users (name, email, password_hash, role_id)
                    VALUES (?, ?, ?, 1)
                """;

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            String hash = BCrypt.hashpw(password, BCrypt.gensalt(12));

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, hash);

            int rows = ps.executeUpdate();
            if (rows == 0) {
                System.out.println("Не удалось создать пользователя");
                return;
            }

            App.setRoot("login");
        } catch (SQLException e) {
            if ("23505".equals(e.getSQLState())) {
                System.out.println("Пользователь с таким email уже существует");
            }
        }

    }

}
