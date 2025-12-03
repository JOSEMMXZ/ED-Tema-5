module com.josephsystems.moiquicksort_01 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.josephsystems.moiquicksort_01 to javafx.fxml;
    exports com.josephsystems.moiquicksort_01;
    exports com.josephsystems.moiquicksort_01.Controller;
    opens com.josephsystems.moiquicksort_01.Controller to javafx.fxml;
}