module desktopapps.demo {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.sql;

    opens desktopapps.demo to javafx.fxml;
    exports desktopapps.demo;
    exports desktopapps.demo.controllers;
    exports desktopapps.demo.models;
    opens desktopapps.demo.models to javafx.fxml;
    opens desktopapps.demo.controllers to javafx.fxml;

}