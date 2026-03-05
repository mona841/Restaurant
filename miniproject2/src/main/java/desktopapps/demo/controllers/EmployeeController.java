package desktopapps.demo.controllers;

import desktopapps.demo.models.EmployeeModel;
import desktopapps.demo.models.EmployeeStore;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 * Controller class for managing employee data in the application.
 * <p>
 * This controller handles all user interactions with the employee management interface,
 * including adding, updating, and deleting employee records. It manages the connection
 * between the UI components and the underlying data store.
 * </p>
 */
public class EmployeeController {
    // Table components
    @FXML private TableView<EmployeeModel> employeeTable;
    @FXML private TableColumn<EmployeeModel, String> idCol;
    @FXML private TableColumn<EmployeeModel, String> nameCol;
    @FXML private TableColumn<EmployeeModel, String> genCol;
    @FXML private TableColumn<EmployeeModel, String> posCol;
    @FXML private TableColumn<EmployeeModel, Number> ageCol;
    @FXML private TableColumn<EmployeeModel, Number> salCol;

    // Form fields
    @FXML private TextField idField;
    @FXML private TextField nameField;
    @FXML private RadioButton maleField;
    @FXML private RadioButton femaleField;
    @FXML private Spinner<Integer> ageSpinner;
    @FXML private Slider salSli;

    // Position checkboxes
    @FXML private CheckBox hostCheck;
    @FXML private CheckBox chefCheck;
    @FXML private CheckBox deliveryCheck;
    @FXML private CheckBox waiterCheck;
    @FXML private CheckBox managerCheck;

    // Other
    @FXML private Label errorMsg;
    @FXML private ToggleGroup genderGroup;

    private final EmployeeStore employeeStore = new EmployeeStore();

    /**
     * Initializes the controller after FXML loading is complete.
     * <p>
     * Sets up the table columns, form controls, and event listeners.
     * Configures the spinner, radio buttons, and checkbox behaviors.
     * </p>
     */
    @FXML
    public void initialize() {
        // Initialize spinner
        SpinnerValueFactory.IntegerSpinnerValueFactory spinnerFactory =
                new SpinnerValueFactory.IntegerSpinnerValueFactory(18, 70, 25);
        ageSpinner.setValueFactory(spinnerFactory);

        // Initialize table columns
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        genCol.setCellValueFactory(new PropertyValueFactory<>("gender"));
        posCol.setCellValueFactory(new PropertyValueFactory<>("position"));
        ageCol.setCellValueFactory(new PropertyValueFactory<>("age"));
        salCol.setCellValueFactory(new PropertyValueFactory<>("salary"));

        employeeTable.setItems(employeeStore.getEmployees());

        // Configure gender radio buttons
        genderGroup = new ToggleGroup();
        maleField.setToggleGroup(genderGroup);
        femaleField.setToggleGroup(genderGroup);
        maleField.setSelected(true);

        // Set up position checkbox listeners
        setupPositionCheckboxes();

        // Auto-fill fields when a row is selected
        employeeTable.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                idField.setText(newVal.getId());
                nameField.setText(newVal.getName());
                ageSpinner.getValueFactory().setValue(newVal.getAge());
                salSli.setValue(newVal.getSalary());

                if ("M".equals(newVal.getGender())) {
                    maleField.setSelected(true);
                } else {
                    femaleField.setSelected(true);
                }

                // Reset all position checkboxes
                waiterCheck.setSelected(false);
                chefCheck.setSelected(false);
                deliveryCheck.setSelected(false);
                hostCheck.setSelected(false);
                managerCheck.setSelected(false);

                // Set the correct position
                switch (newVal.getPosition()) {
                    case "Waiter": waiterCheck.setSelected(true); break;
                    case "Chef": chefCheck.setSelected(true); break;
                    case "Delivery": deliveryCheck.setSelected(true); break;
                    case "Host": hostCheck.setSelected(true); break;
                    case "Manager": managerCheck.setSelected(true); break;
                }
            }
        });
    }

    /**
     * Configures position checkboxes to be mutually exclusive.
     * <p>
     * When one checkbox is selected, all others are automatically deselected.
     * </p>
     */
    private void setupPositionCheckboxes() {
        // Make position checkboxes mutually exclusive
        CheckBox[] positionCheckboxes = {waiterCheck, chefCheck, deliveryCheck, hostCheck, managerCheck};

        for (CheckBox checkbox : positionCheckboxes) {
            checkbox.selectedProperty().addListener((obs, wasSelected, isSelected) -> {
                if (isSelected) {
                    for (CheckBox other : positionCheckboxes) {
                        if (other != checkbox) {
                            other.setSelected(false);
                        }
                    }
                }
            });
        }
    }

    /**
     * Handles the action to add a new employee.
     * <p>
     * Validates input fields and adds a new employee to the store if validation passes.
     * Displays error messages for invalid or missing data.
     * </p>
     */
    @FXML
    private void addEmployee() {
        try {
            String id = idField.getText();
            String name = nameField.getText();
            String position = getSelectedPosition();
            int age = ageSpinner.getValue();
            int salary = (int) salSli.getValue();
            String gender = maleField.isSelected() ? "M" : "F";

            if (id.isEmpty() || name.isEmpty() || position.isEmpty()) {
                errorMsg.setText("                                 Please fill all required fields!");
                return;
            }

            EmployeeModel emp = new EmployeeModel(id, name, position, age, salary, gender);
            employeeStore.addEmployee(emp);
            clearFields();
            errorMsg.setText("");

        } catch (Exception e) {
            errorMsg.setText("Error adding employee: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Handles the action to update an existing employee.
     * <p>
     * Validates input fields and updates the selected employee in the store if validation passes.
     * Displays error messages for invalid or missing data.
     * </p>
     */
    @FXML
    private void updateEmployee() {
        EmployeeModel selected = employeeTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            errorMsg.setText("                                         Please select an employee to update!");
            return;
        }

        try {

            String id = idField.getText();
            String name = nameField.getText();
            String position = getSelectedPosition();
            int age = ageSpinner.getValue();
            int salary = (int) salSli.getValue();
            String gender = maleField.isSelected() ? "M" : "F";

            if (id.isEmpty() ||name.isEmpty() || position.isEmpty()) {
                errorMsg.setText("                        Please fill all required fields!");
                return;
            }
            selected.setId(id);
            selected.setName(name);
            selected.setPosition(position);
            selected.setAge(age);
            selected.setSalary(salary);
            selected.setGender(gender);

            employeeTable.refresh();
            clearFields();
            errorMsg.setText("");

        } catch (Exception e) {
            errorMsg.setText("Error updating employee: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Handles the action to delete an employee.
     * <p>
     * Removes the selected employee from the store.
     * Displays an error message if no employee is selected.
     * </p>
     */
    @FXML
    private void deleteEmployee() {
        EmployeeModel selected = employeeTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            errorMsg.setText("                                    Please select an employee to delete!");
            return;
        }

        employeeStore.deleteEmployee(selected);
        clearFields();
        errorMsg.setText("");
    }

    /**
     * Retrieves the currently selected position from the checkboxes.
     * @return The selected position as a String, or empty string if none selected
     */
    private String getSelectedPosition() {
        if (waiterCheck.isSelected()) return "Waiter";
        if (chefCheck.isSelected()) return "Chef";
        if (deliveryCheck.isSelected()) return "Delivery";
        if (hostCheck.isSelected()) return "Host";
        if (managerCheck.isSelected()) return "Manager";
        return "";
    }

    /**
     * Clears all input fields and resets them to default values.
     */
    private void clearFields() {
        idField.clear();
        nameField.clear();
        ageSpinner.getValueFactory().setValue(25);
        salSli.setValue(200);
        maleField.setSelected(true);
        waiterCheck.setSelected(false);
        chefCheck.setSelected(false);
        deliveryCheck.setSelected(false);
        hostCheck.setSelected(false);
        managerCheck.setSelected(false);
    }
}