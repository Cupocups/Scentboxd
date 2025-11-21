module com.example.scentboxd {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.logging;


    opens com.example.scentboxd to javafx.fxml;
    exports com.example.scentboxd.model;
    exports com.example.scentboxd.service;
//    exports com.example.scentboxd.ui;
//    exports com.example.scentboxd.exception;
//    exports com.example.scentboxd.network;
}