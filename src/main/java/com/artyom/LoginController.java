package com.artyom;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.mindrot.jbcrypt.BCrypt;

import com.artyom.db.DatabaseConnection;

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
    void onLoginButton(ActionEvent event) throws SQLException {
        String email = emailInput.getText();
        String password = passwordInput.getText();

        if (email == null || !email.contains("@")) {
            System.out.println("Недействильный email");
            return;
        }

        if (password.length() < 4) {
            System.out.println("Пароль должен содержать минимум 4 символов");
            return;
        }

        String sql = """
                    SELECT u.id, u.name, u.email, u.password_hash, u.created_at, u.status, r.name as role_name
                    FROM public.users u
                    join roles r
                    on u.role_id = r.id
                    WHERE email=?;
                """;

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    System.out.println("Пользователь с таким email не найден");
                    return;
                }

                String storedHash = rs.getString("password_hash");

                if (!BCrypt.checkpw(password, storedHash)) {
                    System.out.println("Неверный пароль");
                    return;
                }

                int userId = rs.getInt("id");
                String userName = rs.getString("name");
                String role_name = rs.getString("role_name");

                System.out.println("Добро пожаловать, " + userName + " (id=" + userId + ", role: " + role_name +")");
            }
        }
    }

    @FXML
    void onRegistrationPage(ActionEvent event) throws IOException {
        App.setRoot("registration");
    }

}
