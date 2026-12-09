package ensisa.graph.view;

import java.util.HashMap;
import java.util.Map;

import ensisa.graph.model.Point;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;

public class ModelLayer extends Pane {
    private final Map<Point, Circle> nodes = new HashMap<>();

    public ModelLayer(ObservableList<Point> points) {
        // Ce n'est pas cette vue qui traite les événements utilisateur
        setMouseTransparent(true);

        // État initial (si le modèle contient déjà des segments)
        points.forEach(this::addCircle);

        // Synchronisation continue avec le modèle
        points.addListener((ListChangeListener<Point>) change -> {
            while (change.next()) {
                change.getRemoved().forEach(this::removeCircle);
                change.getAddedSubList().forEach(this::addCircle);
            }
        });
    }

    private void bind(Circle circle, Point point) {
        circle.centerXProperty().bind(point.xProperty());
        circle.centerXProperty().bind(point.yProperty());
    }

    private void unbind(Circle circle) {
        circle.centerXProperty().unbind();
        circle.centerYProperty().unbind();
    }

    public void addCircle(Point point) {
        Circle circle = new Circle();
        bind(circle, point);
        nodes.put(point, circle);
        getChildren().add(circle);
    }

    public void removeCircle(Point point) {
        Circle circle = nodes.remove(point);
        if (circle != null) {
            unbind(circle);
            getChildren().remove(circle);
        }
    }

}
