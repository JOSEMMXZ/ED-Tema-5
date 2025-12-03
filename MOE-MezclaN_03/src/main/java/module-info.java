module com.josephsystems.moemezclan_03 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.josephsystems.moemezclan_03 to javafx.fxml;
    exports com.josephsystems.moemezclan_03;
}