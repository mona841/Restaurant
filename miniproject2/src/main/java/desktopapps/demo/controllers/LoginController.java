package desktopapps.demo.controllers;

import desktopapps.demo.dbConnection;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.IOException;
import java.sql.*;

/**
 * Controller for the login screen (LoginView.fxml).
 * <p>
 * Handles user authentication by validating credentials against the database.
 * On successful login, redirects to the home view. Displays error messages
 * for invalid credentials or connection issues.
 * </p>
 */
public class LoginController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    /**
     * Handles the login button action.
     * Validates user credentials and navigates to home view on success.
     *
     * @throws IOException if loading the home view fails
     */
    @FXML
    private void handleLogin() throws IOException {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (validateLogin(username, password)) {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/desktopapps/demo/views/HomeView.fxml"));
            Stage stage = (Stage) usernameField.getScene().getWindow();
            stage.setScene(new Scene(loader.load()));
        } else {
            errorLabel.setText("Invalid username or password!");
        }
    }

    /**
     * Validates the provided credentials against the database.
     *
     * @param username The username to validate
     * @param password The password to validate
     * @return true if credentials are valid, false otherwise
     */
    private boolean validateLogin(String username, String password) {
        String query = "SELECT * FROM accounts WHERE username = ? AND password = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);

            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}