package desktopapps.demo;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import java.sql.*;

/**
 * JavaFX application for creating new user accounts in the restaurant management system.
 * Provides a form for entering username and password, with validation and database storage.
 */
public class SignupApplication extends Application {

    /**
     * The main method that launches the application.
     * @param args command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * The main entry point for the JavaFX application.
     * Sets up the signup form with username and password fields, and handles form submission.
     * @param primaryStage the primary stage for this application
     */
    @Override
    public void start(Stage primaryStage) {
        Text title = new Text("Create New Account");
        title.setFill(Color.RED);
        title.setFont(Font.font("Tahoma", FontWeight.BOLD, 32));

        Label usernameLbl = new Label("Username:");
        TextField usernameFld = new TextField();

        Label passwordLbl = new Label("Password:");
        TextField passwordFld = new TextField();

        Label repasswordLbl = new Label("Retype Password:");
        TextField repasswordFld = new TextField();

        Button signupBtn = new Button("Sign up");

        GridPane pane = new GridPane();
        pane.setPadding(new Insets(25));
        pane.setVgap(15);
        pane.setHgap(15);

        pane.add(title, 0, 0, 2, 1);
        pane.add(usernameLbl, 0, 1);
        pane.add(usernameFld, 1, 1);
        pane.add(passwordLbl, 0, 2);
        pane.add(passwordFld, 1, 2);
        pane.add(repasswordLbl, 0, 3);
        pane.add(repasswordFld, 1, 3);
        pane.add(signupBtn, 1, 4);

        Scene scene = new Scene(pane, 375, 250);
        primaryStage.setScene(scene);
        primaryStage.show();

        Alert alert = new Alert(AlertType.NONE);

        /**
         * Event handler for the signup button.
         * Validates input and creates a new account if validation passes.
         */
        signupBtn.setOnAction(evt -> {
            String username = usernameFld.getText();
            String password = passwordFld.getText();
            String repassword = repasswordFld.getText();

            if(username.isEmpty() || password.isEmpty() || repassword.isEmpty())
            {
                alert.setAlertType(AlertType.ERROR);
                alert.setContentText("All fields are required!");
                alert.show();
            }
            else if(!password.equals(repassword)){
                alert.setAlertType(AlertType.ERROR);
                alert.setContentText("Retyped Password does not match initial password!");
                alert.show();
            }
            else{
                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    String dbURL = "jdbc:mysql://localhost:3306/Restaurant_management";
                    String dbUsername = "root";
                    String dbPassword = "123456";
                    Connection conn = DriverManager.getConnection(dbURL, dbUsername, dbPassword);
                    System.out.println(conn);

                    Statement stmt = conn.createStatement();
                    String query = "INSERT INTO Accounts " +
                            "VALUES (\"" + username + "\", \"" + password + "\")";
                    System.out.println(query);
                    stmt.executeUpdate(query);

                    alert.setAlertType(AlertType.INFORMATION);
                    alert.setContentText("Account Successfully Created!");
                    alert.show();

                    stmt.close();
                    conn.close();
                }
                catch(SQLIntegrityConstraintViolationException ex){
                    alert.setAlertType(AlertType.ERROR);
                    alert.setContentText("Username already exists!");
                    alert.show();
                }
                catch(Exception ex){
                    System.out.println(ex);
                }
            }
        });
    }
}