package desktopapps.demo.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Handle navigation from home screen to the management views within the application.
 * <p>
 * Include methods to open views for employees, products, reservations, and placeholders
 * for unimplemented features.
 * </p>
 */
public class HomeController {
    @FXML
    private void openEmployeeManagement() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/desktopapps/demo/views/EmployeeView.fxml"));
        Stage stage = new Stage();
        stage.setTitle("Employee Management");
        stage.setResizable(false);
        stage.setScene(new Scene(loader.load()));
        stage.show();
    }

    @FXML
    private void openProductManagement() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/desktopapps/demo/views/products-view.fxml"));
        Stage stage = new Stage();
        stage.setTitle("Product Management");
        stage.setResizable(false);
        stage.setScene(new Scene(loader.load()));
        stage.show();
    }


    @FXML
    private void openReservationManagement() throws IOException {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/desktopapps/demo/views/ReservationController.fxml"));
        Stage stage = new Stage();
        stage.setTitle("Reservation Management");
        stage.setResizable(false);
        stage.setScene(new Scene(loader.load()));
        stage.show(); }



    private void showNotImplementedAlert(String featureName) {
        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
        alert.setTitle("Feature Coming Soon");
        alert.setHeaderText(null);
        alert.setContentText(featureName + " feature is not implemented yet!");
        alert.showAndWait();
    }
}