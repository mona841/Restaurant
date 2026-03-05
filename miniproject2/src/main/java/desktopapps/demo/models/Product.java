package desktopapps.demo.models;


import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 * Represent a product
 * each product with a name, price and quantity
 */
public class Product {
    private final SimpleStringProperty name;
    private final SimpleIntegerProperty price;
    private final SimpleIntegerProperty quantity;

    /**
     * construct a new product
     * @param name product's name
     * @param price product's price
     * @param quantity product's quantity
     */
    public Product(String name, Integer price, Integer quantity) {
        this.name = new SimpleStringProperty(name);
        this.price = new SimpleIntegerProperty(price);
        this.quantity = new SimpleIntegerProperty(quantity);
    }

    /**
     * @return product's name
     */
    public String getName() {
        return name.get();
    }

    /**
     * @return product's price
     */
    public int getPrice() {
        return price.get();
    }

    /**
     * @return product's quantity
     */
    public int getQuantity() {
        return quantity.get();
    }

    /**
     * @param name the product's new name
     */
    public void setName(String name) {
        this.name.set(name);
    }

    /**
     * @param price the peoduct's new price
     */
    public void setPrice(int price) {
        this.price.set(price);
    }

    /**
     * @param quantity the product's new quantity
     */
    public void setQuantity(int quantity) {
        this.quantity.set(quantity);
    }

    /**
     * Returns property object for product's name
     * @return the {@code StringProperty} representing product's name
     */
    public StringProperty nameProperty() {
        return this.name;
    }

    /**
     * Returns property object for product's price
     * @return the {@code StringProperty} representing product's price
     */
    public IntegerProperty priceProperty() {
        return this.price;
    }

    /**
     * Returns property object for product's quantity
     * @return the {@code StringProperty} representing product's quantity
     */
    public IntegerProperty quantityProperty() {
        return this.quantity;
    }
}