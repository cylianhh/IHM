package ensisa.graph.model;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;

public class Point {
    private final DoubleProperty x;
    private final DoubleProperty y;

    public Point() {
        x = new SimpleDoubleProperty(0);
        y = new SimpleDoubleProperty(0);
    }

    public double getStartX() {
        return x.get();
    }
    
    public DoubleProperty startXProperty() {
        return x;
    }

    public void setStartX(double startX) {
        this.x.set(startX);
    }

    public double getStartY() {
        return y.get();
    }

    public DoubleProperty startYProperty() {
        return y;
    }

    public void setStartY(double startY) {
        this.y.set(startY);
    }

    public void offset(double dx, double dy) {
        setStartX(getStartX() + dx);
        setStartY(getStartY() + dy);
    }
}
