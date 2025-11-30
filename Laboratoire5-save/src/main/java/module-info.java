module com.example.lab5 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    opens com.example.lab5 to javafx.fxml;
    opens com.example.lab5.controller to javafx.fxml;
    opens com.example.lab5.model to javafx.fxml;
    opens com.example.lab5.view to javafx.fxml;

    exports com.example.lab5;
    exports com.example.lab5.controller;
    exports com.example.lab5.model;
    exports com.example.lab5.view;
}
