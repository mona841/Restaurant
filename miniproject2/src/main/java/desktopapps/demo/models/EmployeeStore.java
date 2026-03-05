package desktopapps.demo.models;

import desktopapps.demo.dbConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.sql.*;

/**
 * Store class for managing employee data, including loading from and saving to database.
 * Provides methods for adding, deleting, and retrieving employee records.
 */
public class EmployeeStore {
    private final ObservableList<EmployeeModel> employees = FXCollections.observableArrayList();

    /**
     * Constructs an EmployeeStore and loads employees from the database.
     */
    public EmployeeStore() {
        loadEmployeesFromDB();
    }

    /**
     * Loads all employees from the database into the store.
     */
    private void loadEmployeesFromDB() {
        String query = "SELECT * FROM employees";
        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            employees.clear();
            while (rs.next()) {
                EmployeeModel emp = new EmployeeModel(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getString("position"),
                        rs.getInt("age"),
                        rs.getInt("salary"),
                        rs.getString("gender")
                );
                employees.add(emp);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Gets the observable list of employees.
     * @return the list of employees
     */
    public ObservableList<EmployeeModel> getEmployees() {
        return employees;
    }

    /**
     * Adds a new employee to the store and database.
     * @param emp the employee to add
     */
    public void addEmployee(EmployeeModel emp) {
        String query = "INSERT INTO employees (id, name, gender, position, age, salary) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, emp.getId());
            pstmt.setString(2, emp.getName());
            pstmt.setString(3, emp.getGender());
            pstmt.setString(4, emp.getPosition());
            pstmt.setInt(5, emp.getAge());
            pstmt.setInt(6, emp.getSalary());

            pstmt.executeUpdate();
            employees.add(emp);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Deletes an employee from the store and database.
     * @param emp the employee to delete
     */
    public void deleteEmployee(EmployeeModel emp) {
        String query = "DELETE FROM employees WHERE id = ?";
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, emp.getId());
            pstmt.executeUpdate();
            employees.remove(emp);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}