module com.example.velocitejavafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.velocitejavafx to javafx.fxml;
    exports com.example.velocitejavafx;
}