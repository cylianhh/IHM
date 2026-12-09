
package ensisa.graph.view;

import ensisa.graph.model.Point;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public final class PreviewLayer extends Pane {

    private Circle preview;

    public PreviewLayer() {
        setMouseTransparent(true);
    }

    public void showPreview(Point center, double radius) {
        clearPreview();

        preview = new Circle();

        preview.centerXProperty().bind(center.xProperty());
        preview.centerYProperty().bind(center.yProperty());

        preview.setRadius(radius);
        preview.setFill(null);
        preview.setStroke(Color.BLACK);
        preview.setStrokeWidth(2.0);

        getChildren().add(preview);
    }

    public void clearPreview() {
        if (preview != null) {
            preview.centerXProperty().unbind();
            preview.centerYProperty().unbind();

            getChildren().remove(preview);
            preview = null;
        }
    }
}
