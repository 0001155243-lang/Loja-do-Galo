module com.example.sistemascomercenike {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.sistemascomercenike to javafx.fxml;
    exports com.example.sistemascomercenike;
    exports com.example.sistemascomercenike.controller;
    opens com.example.sistemascomercenike.controller to javafx.fxml;
}