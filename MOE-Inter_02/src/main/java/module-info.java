module com.josephsystems.moeinter_02 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.josephsystems.moeinter_02 to javafx.fxml;
    exports com.josephsystems.moeinter_02;
}