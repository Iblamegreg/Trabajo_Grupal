module org.example.trabajogrupal {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.trabajogrupal to javafx.fxml;
    exports org.example.trabajogrupal;
}