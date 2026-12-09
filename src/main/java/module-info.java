module ensisa {
    requires javafx.controls;
    requires javafx.fxml;

    opens ensisa.graph to javafx.fxml;
    exports ensisa.graph;
    // exports ensisa.graph.model;
}
