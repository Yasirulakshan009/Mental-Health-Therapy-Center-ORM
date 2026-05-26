module ijse.theropy_system {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;

    opens ijse.theropy_system to javafx.fxml;
    exports ijse.theropy_system;
}