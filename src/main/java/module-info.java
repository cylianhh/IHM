module ensisa {
    requires transitive javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    opens ensisa.graph to javafx.fxml;
    exports ensisa.graph;
    exports ensisa.graph.model;
}
