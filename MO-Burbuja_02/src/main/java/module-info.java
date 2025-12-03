module com.josephsystems.moburbuja_02 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.josephsystems.moburbuja_02 to javafx.fxml;
    exports com.josephsystems.moburbuja_02;
    exports com.josephsystems.moburbuja_02.Controller;
    opens com.josephsystems.moburbuja_02.Controller to javafx.fxml;
}