module com.example.fileintegritychecker {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.fileintegritychecker to javafx.fxml;
    exports com.example.fileintegritychecker;
}