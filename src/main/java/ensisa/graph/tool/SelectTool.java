package ensisa.graph.tool;

import ensisa.graph.model.Document;
import ensisa.graph.model.Point;
import ensisa.graph.view.PreviewLayer;
import javafx.scene.input.MouseEvent;

public class SelectTool implements Tool {
    private static final double HIT_RADIUS = 8.0;

    enum State { initial, creating, dragging }

    private State state;
    private final Document document;
    private final PreviewLayer preview;
    private Point point;
    private double lastX;
    private double lastY;

    public SelectTool(Document document, PreviewLayer preview) {
        this.document = document;
        this.preview = preview;
        this.state = State.initial;
    }

    private Point findPointAt(double x, double y) {
        double maxDistSq = HIT_RADIUS * HIT_RADIUS;
        for (Point p : document.getPoints()) {
            double dx = x - p.getStartX();
            double dy = y - p.getStartY();
            if (dx * dx + dy * dy <= maxDistSq) {
                return p;
            }
        }
        return null;
    }

    @Override
    public void mousePressed(MouseEvent event) {
        if (!event.isPrimaryButtonDown()) {
            return;
        }
        double x = event.getX();
        double y = event.getY();
        lastX = x;
        lastY = y;

        Point hit = findPointAt(x, y);
        if (hit != null) {
            point = hit;
            state = State.dragging;
        } else {
            Point created = new Point();
            created.setStartX(x);
            created.setStartY(y);
            point = created;
            state = State.creating;
            preview.showPreview(point);
        }
    }

    @Override
    public void mouseDragged(MouseEvent event) {
        if (!event.isPrimaryButtonDown() || point == null) {
            return;
        }
        double x = event.getX();
        double y = event.getY();
        double deltaX = x - lastX;
        double deltaY = y - lastY;

        if (state == State.creating) {
            point.setStartX(x);
            point.setStartY(y);
        } else if (state == State.dragging) {
            point.offset(deltaX, deltaY);
        }

        lastX = x;
        lastY = y;
    }

    @Override
    public void mouseReleased(MouseEvent event) {
        if (state == State.creating && point != null) {
            point.setStartX(event.getX());
            point.setStartY(event.getY());
            preview.clearPreview();
            document.getPoints().add(point);
        }
        point = null;
        state = State.initial;
    }
}