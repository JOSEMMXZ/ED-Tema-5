module com.josephsystems.moburbuja01 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.josephsystems.moburbuja01 to javafx.fxml;
    exports com.josephsystems.moburbuja01;
    exports com.josephsystems.moburbuja01.Controller;
    opens com.josephsystems.moburbuja01.Controller to javafx.fxml;
}