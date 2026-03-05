package desktopapps.demo.models;

import desktopapps.demo.dbConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.sql.*;
import java.time.LocalDate;

/**
 * Store class for managing reservation data, including loading from and saving to database.
 * Provides methods for adding, removing, updating, and retrieving reservation records.
 */
public class ReservationStore {
    private final ObservableList<Reservation> reservations = FXCollections.observableArrayList();

    /**
     * Constructs a ReservationStore and loads reservations from the database.
     */
    public ReservationStore() {
        loadReservationsFromDB();
    }

    /**
     * Loads all reservations from the database into the store.
     */
    private void loadReservationsFromDB() {
        String query = "SELECT * FROM reservations";
        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            reservations.clear();
            while (rs.next()) {
                Reservation reservation = new Reservation(
                        rs.getString("customer_name"),
                        rs.getString("phone"),
                        rs.getInt("table_for"),
                        rs.getString("seating_preference"),
                        rs.getDate("reservation_date").toLocalDate(),
                        rs.getString("status")
                );
                reservations.add(reservation);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Gets the observable list of reservations.
     * @return the list of reservations
     */
    public ObservableList<Reservation> getReservations() {
        return reservations;
    }

    /**
     * Adds a new reservation to the store and database.
     * @param reservation the reservation to add
     */
    public void addReservation(Reservation reservation) {
        String query = "INSERT INTO reservations (customer_name, phone, table_for, seating_preference, reservation_date, status) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, reservation.getCustomerName());
            pstmt.setString(2, reservation.getPhone());
            pstmt.setInt(3, reservation.getTableFor());
            pstmt.setString(4, reservation.getSeatingPreference());
            pstmt.setDate(5, Date.valueOf(reservation.getDate()));
            pstmt.setString(6, reservation.getStatus());

            pstmt.executeUpdate();
            reservations.add(reservation);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Removes a reservation from the store and database.
     * @param reservation the reservation to remove
     */
    public void removeReservation(Reservation reservation) {
        String query = "DELETE FROM reservations WHERE customer_name = ? AND phone = ? AND table_for = ? AND reservation_date = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, reservation.getCustomerName());
            pstmt.setString(2, reservation.getPhone());
            pstmt.setInt(3, reservation.getTableFor());
            pstmt.setDate(4, Date.valueOf(reservation.getDate()));

            pstmt.executeUpdate();
            reservations.remove(reservation);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Updates a reservation in the store and database.
     * @param reservation the reservation to update
     * @param customerName the new customer name
     * @param phone the new phone number
     * @param tableFor the new table size
     * @param seatingPreferences the new seating preference
     * @param date the new reservation date
     * @param status the new status
     */
    public void updateReservation(Reservation reservation, String customerName, String phone, Integer tableFor,
                                  String seatingPreferences, LocalDate date, String status) {
        String query = "UPDATE reservations SET customer_name = ?, phone = ?, table_for = ?, seating_preference = ?, reservation_date = ?, status = ? WHERE customer_name = ? AND phone = ? AND table_for = ? AND reservation_date = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, customerName);
            pstmt.setString(2, phone);
            pstmt.setInt(3, tableFor);
            pstmt.setString(4, seatingPreferences);
            pstmt.setDate(5, Date.valueOf(date));
            pstmt.setString(6, status);
            pstmt.setString(7, reservation.getCustomerName());
            pstmt.setString(8, reservation.getPhone());
            pstmt.setInt(9, reservation.getTableFor());
            pstmt.setDate(10, Date.valueOf(reservation.getDate()));

            pstmt.executeUpdate();

            reservation.setCustomerName(customerName);
            reservation.setPhone(phone);
            reservation.setTableFor(tableFor);
            reservation.setSeatingPreference(seatingPreferences);
            reservation.setDate(date);
            reservation.setStatus(status);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}