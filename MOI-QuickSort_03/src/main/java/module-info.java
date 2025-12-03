module com.josephsystems.moiquicksort_03 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.josephsystems.moiquicksort_03 to javafx.fxml;
    exports com.josephsystems.moiquicksort_03;
    exports com.josephsystems.moiquicksort_03.Controller;
    opens com.josephsystems.moiquicksort_03.Controller to javafx.fxml;
}