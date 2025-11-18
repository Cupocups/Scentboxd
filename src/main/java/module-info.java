module com.example.scentboxd {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.scentboxd to javafx.fxml;
    exports com.example.scentboxd;
}