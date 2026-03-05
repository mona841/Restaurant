package desktopapps.demo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Main application class for the restaurant management system.
 * Loads and displays the login view when the application starts.
 */
public class Main extends Application {
    /**
     * The main entry point for the JavaFX application.
     * @param primaryStage the primary stage for this application
     * @throws Exception if the view cannot be loaded
     */
    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/desktopapps/demo/views/LoginView.fxml"));
        primaryStage.setTitle("Restaurant Login");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    /**
     * The main method that launches the application.
     * @param args command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
}