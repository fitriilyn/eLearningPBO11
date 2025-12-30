module com.example.pbo_elearning11 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.pbo_elearning11 to javafx.fxml;
    exports com.example.pbo_elearning11;
}