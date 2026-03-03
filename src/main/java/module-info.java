module gestores.de.disposicion {
    requires javafx.fxml;
    requires javafx.controls;
    //requires java.desktop;
    opens org.example to javafx.fxml, javafx.controls, javafx.graphics;
}

