package desktopapps.demo.controllers;



import desktopapps.demo.models.Product;
import desktopapps.demo.models.ProductsStore;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;


public class ProductController {
    /**
     * control product view in application
     * handles user interaction (update, insert, delete a product)
     */
    @FXML private Button addBtn;
    @FXML private TableColumn<Product, SimpleIntegerProperty> priceCol;
    @FXML private TextField priceFld;
    @FXML private TableColumn<Product, SimpleIntegerProperty> quantityCol;
    @FXML private TextField quantityFld;
    @FXML private Button deleteBtn;
    @FXML private TableColumn<Product, SimpleStringProperty> nameCol;
    @FXML private TextField nameFld;
    @FXML private TableView<Product> productsTable;
    @FXML private Button updateBtn;
    @FXML private Text errorMsg;

    //the above line allow us to access and edit UI from our code here
    //Creating a private ProductsStore class, that cannot be changed to manage the list of products.
    private final ProductsStore productStore = new ProductsStore();

    /**
     * initialize product view
     * method is called automatically when fxml file is loaded
     */
    @FXML
    public void initialize() {
        //link the columns (nameCol, priceCol, quantityCol) to the corresponding property of each Product object (get method)
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        quantityCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));

        //Getting the list of products from the ProductsStore and stores it in a variable
        ObservableList<Product> product = productStore.getProductsList();
        //Displaying those products list in the table
        productsTable.setItems(product);

        productsTable.getSelectionModel().selectedItemProperty().addListener(evt -> { //if the user selects one of the products in the table, it runs the code that follows it
            Product selectedProduct = productsTable.getSelectionModel().getSelectedItem(); //Gets the product that's selected from the table
            if (selectedProduct != null) {
                nameFld.setText(selectedProduct.getName());
                priceFld.setText(Integer.toString(selectedProduct.getPrice()));
                quantityFld.setText(Integer.toString(selectedProduct.getQuantity()));
            }
        });
    }

    /**
     * add product based on the input of the user
     */
    @FXML
    public void addProduct() {
        String error = "";
        boolean isValid = true; //initially, input is valid (changed if errors are found)

        String name = nameFld.getText();
        // if it's empty, error message displayed and validity becomes false
        if (name.isEmpty()) {
            error += "Error: Name is required\n";
            isValid = false;
        }

        Integer price = null; //declare an integer variable that will store the price, initially null
        if (priceFld.getText().isEmpty()) {
            error += "Error: Price is required\n";
            isValid = false;
        } else try { // if not empty, try converting text entered to integer
            price = Integer.parseInt(priceFld.getText());
        } catch (NumberFormatException ex) { //catches an exception if price entered is not a valid number
            //adds an error message and validity becomes false
            error += "Error: Invalid price value!\n";
            isValid = false;
        }

        Integer quantity = null;
        if (quantityFld.getText().isEmpty()) {
            error += "Error: Quantity is required\n";
            isValid = false;
        } else try {
            quantity = Integer.parseInt(quantityFld.getText());
        } catch (NumberFormatException ex) {
            error += "Error: Invalid quantity value!\n";
            isValid = false;
        }
        //if input data is valid, runs the code below
        if (isValid) {
            productStore.addProduct(new Product(name, price, quantity)); //creates new Product object and adds it to the store
            nameFld.setText("");
            priceFld.setText("");
            quantityFld.setText("");
            errorMsg.setText("");
        } else //if not valid generate the error message
            errorMsg.setText(error);
    }

    /**
     * delete the product that the user selected
     */
    @FXML
    void deleteProduct() {
        Product selectedProduct = productsTable.getSelectionModel().getSelectedItem(); //Gets the product that's selected from the table
        //if it is not null, the product selected will be deleted
        if (selectedProduct != null) {
            productStore.deleteProduct(selectedProduct);
        }
    }

    /**
     * update a product
     */
    @FXML
    void updateProduct() {
        Product selectedProduct = productsTable.getSelectionModel().getSelectedItem(); //Gets the product that's selected from the table

        //if not null, clear erroR message, validity is true
        if (selectedProduct != null) {
            String error = "";
            boolean isValid = true;

            String name = nameFld.getText();
            if (name.isEmpty()) {
                error += "Error: Name is required!\n";
                isValid = false;
            }

            Integer price = null;
            if (priceFld.getText().isEmpty()) {
                error += "Error: Price is required!\n";
                isValid = false;
            } else try {
                price = Integer.parseInt(priceFld.getText());
            } catch (NumberFormatException ex) {
                error += "Error: Invalid price value!\n";
                isValid = false;
            }

            Integer quantity = null;
            if (quantityFld.getText().isEmpty()) {
                error += "Error: Quantity is required!\n";
                isValid = false;
            } else try {
                quantity = Integer.parseInt(quantityFld.getText());
            } catch (NumberFormatException ex) {
                error += "Error: Invalid quantity value!\n";
                isValid = false;
            }

            if (isValid) {
                productStore.updateProduct(selectedProduct, name, price, quantity);
                errorMsg.setText("");
            } else {
                errorMsg.setText(error);
            }
        }


    }

}