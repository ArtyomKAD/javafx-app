module com.artyom {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires jbcrypt;
    requires org.postgresql.jdbc;

    opens com.artyom to javafx.fxml;
    exports com.artyom;
}
