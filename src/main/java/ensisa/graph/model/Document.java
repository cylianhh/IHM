package ensisa.graph.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Document {
    private final ObservableList<Point> points;

    public Document() {
        points = FXCollections.observableArrayList();
    }
    public ObservableList<Point> getPoints() {
        return points;
    }
}