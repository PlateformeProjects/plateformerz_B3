module com.example {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires jbcrypt;
    requires javafx.graphics;

    exports com.example;
    exports com.example.controllers;

    opens com.example to javafx.fxml;
    opens com.example.controllers;
    opens com.example.models to javafx.base, javafx.fxml;
}
