module com.example.ukolicek2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.ukolicek2 to javafx.fxml;
    exports com.example.ukolicek2;
}