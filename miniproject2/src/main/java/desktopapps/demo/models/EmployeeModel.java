package desktopapps.demo.models;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 * Model class representing an employee in the restaurant management system.
 * Contains properties for employee ID, name, position, age, salary, and gender.
 */
public class EmployeeModel {
    private final SimpleStringProperty id;
    private final SimpleStringProperty name;
    private final SimpleStringProperty position;
    private final SimpleIntegerProperty age;
    private final SimpleIntegerProperty salary;
    private final SimpleStringProperty gender;

    /**
     * Constructs an EmployeeModel with the specified details.
     *
     * @param id       the employee ID
     * @param name     the employee name
     * @param position the employee position
     * @param age      the employee age
     * @param salary   the employee salary
     * @param gender   the employee gender
     */
    public EmployeeModel(String id, String name, String position, int age, int salary, String gender) {
        this.id = new SimpleStringProperty(id);
        this.name = new SimpleStringProperty(name);
        this.position = new SimpleStringProperty(position);
        this.age = new SimpleIntegerProperty(age);
        this.salary = new SimpleIntegerProperty(salary);
        this.gender = new SimpleStringProperty(gender);
    }

    // Getters/Setters for ID
    /**
     * Gets the employee ID.
     * @return the employee ID
     */
    public String getId() { return id.get(); }

    /**
     * Sets the employee ID.
     * @param id the new employee ID
     */
    public void setId(String id) { this.id.set(id); }

    /**
     * Gets the ID property.
     * @return the ID property
     */
    public StringProperty idProperty() { return id; }

    // Getters/Setters for Name
    /**
     * Gets the employee name.
     * @return the employee name
     */
    public String getName() { return name.get(); }

    /**
     * Sets the employee name.
     * @param name the new employee name
     */
    public void setName(String name) { this.name.set(name); }

    /**
     * Gets the name property.
     * @return the name property
     */
    public StringProperty nameProperty() { return name; }

    // Getters/Setters for Position
    /**
     * Gets the employee position.
     * @return the employee position
     */
    public String getPosition() { return position.get(); }

    /**
     * Sets the employee position.
     * @param position the new employee position
     */
    public void setPosition(String position) { this.position.set(position); }

    /**
     * Gets the position property.
     * @return the position property
     */
    public StringProperty positionProperty() { return position; }

    // Getters/Setters for Age
    /**
     * Gets the employee age.
     * @return the employee age
     */
    public int getAge() { return age.get(); }

    /**
     * Sets the employee age.
     * @param age the new employee age
     */
    public void setAge(int age) { this.age.set(age); }

    /**
     * Gets the age property.
     * @return the age property
     */
    public IntegerProperty ageProperty() { return age; }

    // Getters/Setters for Salary
    /**
     * Gets the employee salary.
     * @return the employee salary
     */
    public int getSalary() { return salary.get(); }

    /**
     * Sets the employee salary.
     * @param salary the new employee salary
     */
    public void setSalary(int salary) { this.salary.set(salary); }

    /**
     * Gets the salary property.
     * @return the salary property
     */
    public IntegerProperty salaryProperty() { return salary; }

    // Getters/Setters for Gender
    /**
     * Gets the employee gender.
     * @return the employee gender
     */
    public String getGender() { return gender.get(); }

    /**
     * Sets the employee gender.
     * @param gender the new employee gender
     */
    public void setGender(String gender) { this.gender.set(gender); }

    /**
     * Gets the gender property.
     * @return the gender property
     */
    public StringProperty genderProperty() { return gender; }
}