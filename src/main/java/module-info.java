module org.example.serwis_aukcyjny {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.serwis_aukcyjny to javafx.fxml;
    exports org.example.serwis_aukcyjny;
}