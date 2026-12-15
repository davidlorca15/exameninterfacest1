module com.cesur.tallerautoplus {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.cesur.taller to javafx.fxml;
    opens com.cesur.taller.controller to javafx.fxml;

    exports com.cesur.taller;
    exports com.cesur.taller.controller;
    exports com.cesur.taller.model;
    exports com.cesur.taller.data;
}
