module com.josephsystems.moiradix_03 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.josephsystems.moiradix_03 to javafx.fxml;
    exports com.josephsystems.moiradix_03;
}