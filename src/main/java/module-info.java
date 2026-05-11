module com.example.minion1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.minion1 to javafx.fxml;
    exports com.example.minion1;
}