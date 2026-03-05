package desktopapps.demo.models;

import javafx.beans.property.*;
import javafx.fxml.FXML;
import javafx.scene.control.RadioButton;
import java.time.LocalDate;

/**
 * Model class representing a reservation in the restaurant management system.
 * Contains properties for customer name, phone, table size, date, status, and seating preferences.
 */
public class Reservation {
    private final SimpleStringProperty customerName;
    private final SimpleStringProperty phone;
    private final SimpleIntegerProperty tableFor;
    private final SimpleObjectProperty date;
    private final SimpleStringProperty status; //pending confirmed cancelled
    private final SimpleStringProperty seatingPreferences;


    /**
     * Constructs a Reservation with the specified details.
     *
     * @param customerName the customer name
     * @param phone the customer phone number
     * @param tableFor the number of people the table is for
     * @param seatingPreferences the seating preference
     * @param date the reservation date
     * @param status the reservation status
     */
    public Reservation(String customerName, String phone, Integer tableFor, String seatingPreferences, Object date, String status) {
        this.customerName=new SimpleStringProperty(customerName);
        this.tableFor=new SimpleIntegerProperty(tableFor);
        this.phone=new SimpleStringProperty(phone);
        this.date=new SimpleObjectProperty<>(date);
        this.status=new SimpleStringProperty(status);
        this.seatingPreferences=new SimpleStringProperty(seatingPreferences);
    }

    /**
     * Gets the customer name.
     * @return the customer name
     */
    public String getCustomerName() {
        return customerName.get();
    }

    /**
     * Gets the table size.
     * @return the number of people the table is for
     */
    public int getTableFor() {
        return tableFor.get();
    }

    /**
     * Gets the customer phone number.
     * @return the phone number
     */
    public String getPhone() {
        return phone.get();
    }

    /**
     * Gets the reservation date.
     * @return the reservation date
     */
    public LocalDate getDate() {
        return (LocalDate) date.get();
    }

    /**
     * Gets the reservation status.
     * @return the status
     */
    public String getStatus() {
        return status.get();
    }

    /**
     * Gets the seating preference.
     * @return the seating preference
     */
    public String getSeatingPreference() {
        return seatingPreferences.get();
    }

    /**
     * Sets the customer name.
     * @param customerName the new customer name
     */
    public void setCustomerName(String customerName) {
        this.customerName.set(customerName);
    }

    /**
     * Sets the table size.
     * @param tableFor the new number of people the table is for
     */
    public void setTableFor(int tableFor) {
        this.tableFor.set(tableFor);
    }

    /**
     * Sets the customer phone number.
     * @param phone the new phone number
     */
    public void setPhone(String phone) {
        this.phone.set(phone);
    }

    /**
     * Sets the reservation date.
     * @param date the new reservation date
     */
    public void setDate(Object date) {
        this.date.set(date);
    }

    /**
     * Sets the reservation status.
     * @param reservationstatus the new status
     */
    public void setStatus(String reservationstatus) {
        this.status.set(reservationstatus);
    }

    /**
     * Sets the seating preference.
     * @param seatingPreferences the new seating preference
     */
    public void setSeatingPreference(String seatingPreferences) {
        this.seatingPreferences.set(seatingPreferences);
    }
}



