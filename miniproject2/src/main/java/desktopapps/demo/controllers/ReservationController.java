package desktopapps.demo.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import desktopapps.demo.models.Reservation;
import desktopapps.demo.models.ReservationStore;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

/**
 * Controller class for managing reservation operations in the application.
 * <p>
 * This controller handles all user interactions with the reservation management interface,
 * including adding, updating, and deleting reservations. It manages the connection between
 * the UI components and the underlying data store.
 * </p>
 */
public class ReservationController {

    // Table columns
    @FXML private TableColumn<Reservation, SimpleStringProperty> customerNameColumn, phoneColumn;
    @FXML private TableColumn<Reservation, Number> dateColumn, tableForColumn;
    @FXML private TableColumn<Reservation, String> seatsColumn, statusColumn;

    // Table view
    public TableView<Reservation> tableView;

    // Form fields
    @FXML private TextField customerNameField, phoneField;

    // Radio buttons for seating preferences
    @FXML private RadioButton indoor, outdoor, bar;

    // Radio buttons for status
    @FXML private RadioButton pending, confirmed, cancelled;

    // Other form controls
    @FXML private Spinner<Integer> tableForField;
    @FXML private DatePicker dateField;

    // Error message display
    @FXML private Label errorMsg;

    private final ReservationStore reservations = new ReservationStore();

    /**
     * Initializes the controller after FXML loading is complete.
     * <p>
     * Sets up the table columns, form controls, and event listeners.
     * Configures the spinner and table view behaviors.
     * </p>
     */
    @FXML
    public void initialize() {
        tableForField.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 200, 1));

        // Set up table column bindings
        customerNameColumn.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phone"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        seatsColumn.setCellValueFactory(new PropertyValueFactory<>("seatingPreference"));
        tableForColumn.setCellValueFactory(new PropertyValueFactory<>("tableFor"));

        // Load reservations into table
        tableView.setItems(reservations.getReservations());

        // Set up selection listener
        tableView.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                customerNameField.setText(newVal.getCustomerName());
                phoneField.setText(newVal.getPhone());
                dateField.setValue(newVal.getDate());
                tableForField.getValueFactory().setValue(newVal.getTableFor());

                // Set selected radio button for seating preference
                setSeatingRadioButton(newVal.getSeatingPreference());

                // Set selected radio button for status
                setStatusRadioButton(newVal.getStatus());
            }
        });
    }

    /**
     * Handles the action to add a new reservation.
     * @param event The action event triggering this method
     */
    @FXML
    void addReservation(ActionEvent event) {
        String error = "";
        boolean isValid = true;
        String customerName = customerNameField.getText().trim();
        String phone = phoneField.getText().trim();

        if (customerName.isEmpty()) {
            error += "Name is required.\n";
            isValid = false;
        }
        if (phone.isEmpty()) {
            error += "Phone is required.\n";
            isValid = false;
        }

        String seatingPreference = getSelectedSeatingPreference();
        if (seatingPreference.isEmpty()) {
            error += "Seating preference is required.\n";
            isValid = false;
        }

        String status = getSelectedStatus();
        if (status.isEmpty()) {
            error += "Status is required.\n";
            isValid = false;
        }

        Integer tableFor = tableForField.getValue();
        if (tableFor == null) {
            error += "Table for is required.\n";
            isValid = false;
        }
        LocalDate date = dateField.getValue();
        if (date == null) {
            error += "Date is required.\n";
            isValid = false;
        }

        if (isValid) {
            reservations.addReservation(new Reservation(customerName, phone, tableFor, seatingPreference, date, status));
            clearFields();
        } else {
            errorMsg.setText(error);
        }
    }

    /**
     * Handles the action to delete a reservation.
     * @param event The action event triggering this method
     */
    @FXML
    void deleteReservation(ActionEvent event) {
        Reservation reservation = tableView.getSelectionModel().getSelectedItem();
        if (reservation != null) {
            reservations.removeReservation(reservation);
        }
    }

    /**
     * Handles the action to update an existing reservation.
     * @param event The action event triggering this method
     */
    @FXML
    void updateReservation(ActionEvent event) {
        Reservation reservation = tableView.getSelectionModel().getSelectedItem();
        if (reservation != null) {
            String error = "";
            boolean isValid = true;
            String customerName = customerNameField.getText().trim();
            if (customerName.isEmpty()) {
                error += "Name is required.\n";
                isValid = false;
            }

            String phone = phoneField.getText().trim();
            if (phone.isEmpty()) {
                error += "Phone is required.\n";
                isValid = false;
            }

            String seatingPreference = getSelectedSeatingPreference();
            if (seatingPreference.isEmpty()) {
                error += "Seating preference is required.\n";
                isValid = false;
            }

            String status = getSelectedStatus();
            if (status.isEmpty()) {
                error += "Status is required.\n";
                isValid = false;
            }

            Integer tableFor = tableForField.getValue();
            if (tableFor == null) {
                error += "Table for is required.\n";
                isValid = false;
            }
            LocalDate date = dateField.getValue();
            if (date == null) {
                error += "Date is required.\n";
                isValid = false;
            }

            if (isValid) {
                reservations.updateReservation(reservation, customerName, phone, tableFor, seatingPreference, date, status);
                tableView.refresh();
                errorMsg.setText("");
                clearFields();
            } else {
                errorMsg.setText(error);
            }
        }
    }

    /**
     * Gets the currently selected seating preference from radio buttons.
     * @return The selected seating preference or empty string if none selected
     */
    private String getSelectedSeatingPreference() {
        if (indoor.isSelected()) return "Indoor";
        if (outdoor.isSelected()) return "Outdoor";
        if (bar.isSelected()) return "Bar";
        return "";
    }

    /**
     * Gets the currently selected status from radio buttons.
     * @return The selected status or empty string if none selected
     */
    private String getSelectedStatus() {
        if (pending.isSelected()) return "Pending";
        if (confirmed.isSelected()) return "Confirmed";
        if (cancelled.isSelected()) return "Cancelled";
        return "";
    }

    /**
     * Sets the seating preference radio buttons based on the given value.
     * @param seatingPreference The seating preference to select
     */
    private void setSeatingRadioButton(String seatingPreference) {
        if ("Indoor".equals(seatingPreference)) indoor.setSelected(true);
        else if ("Outdoor".equals(seatingPreference)) outdoor.setSelected(true);
        else if ("Bar".equals(seatingPreference)) bar.setSelected(true);
    }

    /**
     * Sets the status radio buttons based on the given value.
     * @param status The status to select
     */
    private void setStatusRadioButton(String status) {
        if (status.equals("Pending")) pending.setSelected(true);
        else if (status.equals("Confirmed")) confirmed.setSelected(true);
        else if (status.equals("Cancelled")) cancelled.setSelected(true);
    }

    /**
     * Clears all form fields and resets them to default values.
     */
    private void clearFields() {
        customerNameField.clear();
        phoneField.clear();
        tableForField.getValueFactory().setValue(1);
        dateField.setValue(null);
        pending.setSelected(false);
        confirmed.setSelected(false);
        cancelled.setSelected(false);
        indoor.setSelected(false);
        outdoor.setSelected(false);
        bar.setSelected(false);
        errorMsg.setText("");
    }
}