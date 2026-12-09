package ensisa.graph.view;

import ensisa.graph.model.Document;
import ensisa.graph.tool.DrawTool;
import ensisa.graph.tool.SelectTool;
import ensisa.graph.tool.Tool;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;

public final class DrawingSurface extends StackPane {
    private final ObjectProperty<Tool> currentTool;

    public DrawingSurface(Document model) {
        getStyleClass().add("drawing-surface");
        setPrefSize(800, 600);
        setClipping();

        ModelLayer modelLayer = new ModelLayer(model.getPoints());
        PreviewLayer previewLayer = new PreviewLayer();
        getChildren().addAll(modelLayer, previewLayer);
        currentTool = new SimpleObjectProperty<>(new SelectTool(model, previewLayer));

        setOnMousePressed(e -> getCurrentTool().mousePressed(e));
        setOnMouseDragged(e -> getCurrentTool().mouseDragged(e));
        setOnMouseReleased(e -> getCurrentTool().mouseReleased(e));
    }

    public ObjectProperty<Tool> currentToolProperty() {
        return currentTool;
    }

    public Tool getCurrentTool() {
        return currentTool.get();
    }

    public void setCurrentTool(Tool currentTool) {
        this.currentTool.set(currentTool);
    }

    private void setClipping() {
        final Rectangle clip = new Rectangle();

        setClip(clip);
        layoutBoundsProperty().subscribe(bounds -> {
            clip.setWidth(bounds.getWidth());
            clip.setHeight(bounds.getHeight());
        });
    }
}
