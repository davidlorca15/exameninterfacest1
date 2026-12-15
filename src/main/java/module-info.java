module com.cesur.taller {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.cesur.taller to javafx.fxml;
    exports com.cesur.taller;
}