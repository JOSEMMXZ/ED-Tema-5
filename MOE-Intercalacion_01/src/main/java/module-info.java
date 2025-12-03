module com.josephsystems.moeintercalacion_01 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.josephsystems.moeintercalacion_01 to javafx.fxml;
    exports com.josephsystems.moeintercalacion_01;
}