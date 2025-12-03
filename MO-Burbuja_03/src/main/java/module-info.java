module com.josephsystems.moburbuja_03 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.josephsystems.moburbuja_03 to javafx.fxml;
    exports com.josephsystems.moburbuja_03;
}