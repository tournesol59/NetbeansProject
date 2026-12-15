module org.openjfxroot {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;
    requires javafx.graphics;
    requires java.prefs;
    requires javafx.base;
    requires spring.core;
    requires spring.context;
    requires spring.beans;
    requires java.logging;
    requires org.apache.logging.log4j;
    
    opens org.openjaxml to javafx.fxml;
    exports org.openjaxml;
}
