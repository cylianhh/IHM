package ensisa.graph.tool;

import ensisa.graph.model.Document;
import ensisa.graph.model.Point;
import ensisa.graph.view.PreviewLayer;
import javafx.scene.input.MouseEvent;

public class DrawTool implements Tool {
    // private static final double MIN_LENGTH = 3.0;
    private final Document document;
    private final PreviewLayer preview;
    private Point draft;  

    public DrawTool(Document document, PreviewLayer preview) {
        this.document = document;
        this.preview = preview;
    }

    @Override
    public void mousePressed(MouseEvent event) {
        if (event.isPrimaryButtonDown()) {
            draft = new Point();
            draft.setStartX(event.getX());
            draft.setStartY(event.getY());
            preview.showPreview(draft);
        }
    }

    @Override
    public void mouseDragged(MouseEvent event) {
        if (draft == null || !event.isPrimaryButtonDown()) {
            return;
        }
        draft.xProperty().set(event.getX());
        draft.yProperty().set(event.getY());
    }

    @Override
    public void mouseReleased(MouseEvent event) {
        if (draft == null) {
            return;
        }
        draft.xProperty().set(event.getX());
        draft.yProperty().set(event.getY());
        preview.clearPreview();
        document.getPoints().add(draft);
        draft = null;
    }

}