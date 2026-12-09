package ensisa.lines.tool;

import ensisa.lines.Selection;
import ensisa.lines.model.Document;
import ensisa.lines.model.Segment;
import ensisa.lines.view.SelectionLayer;
import javafx.collections.SetChangeListener;
import javafx.scene.input.MouseEvent;

public class SelectTool implements Tool {
    enum State { initial, selection, selectionAtStart, selectionAtEnd }
    private State state;
    private final Document document;
    private final SelectionLayer selectionLayer;
    private final Selection selection;
    private Segment segment;
    private double lastX;
    private double lastY;

    public SelectTool(Document document, SelectionLayer selectionLayer, Selection selection) {
        this.document = document;
        this.selectionLayer = selectionLayer;
        this.selection = selection;
        state = State.initial;

        selection.getSelectedSegments().addListener((SetChangeListener<Segment>)
        change -> {
            if (change.wasRemoved()) {
                selectionLayer.deselectLine(change.getElementRemoved());
            }
            if (change.wasAdded()) {
                selectionLayer.selectLine(change.getElementAdded());
            }
        });
    }

    public Segment findSegmentForPoint(double x, double y) {
        for (var Segment : document.getSegments()) {
            if (selectionLayer.isPointInStartSelectionSquare(x, y, Segment) ||
                selectionLayer.isPointInEndSelectionSquare(x, y, Segment) ||
                selectionLayer.isPointInSegment(x, y, Segment))
                return Segment;
        }
        return null;
    }

    @Override
    public void mousePressed(MouseEvent event) {
        if (event.isPrimaryButtonDown()) {
            state = State.selection;
            lastX = event.getX();
            lastY = event.getY();
            segment = findSegmentForPoint(event.getX(), event.getY());
            if (segment != null) {
                var isSelected = selection.getSelectedSegments().contains(segment);
                if (isSelected && selectionLayer.isPointInStartSelectionSquare(event.getX(), event.getY(), segment)) {
                    state = State.selectionAtStart;
                } else if (isSelected && selectionLayer.isPointInEndSelectionSquare(event.getX(), event.getY(), segment)) {
                    state = State.selectionAtEnd;
                } else {
                if (!event.isShiftDown()) {
                    if (!isSelected)
                        selection.selectSegment(segment, false);
                } else if (isSelected) selection.deselectSegment(segment);
                else selection.selectSegment(segment, true);
                }
                } else {
                    if (!event.isShiftDown()) selection.deselectAll();
            }
        }
    }

    @Override
    public void mouseReleased(MouseEvent event) {
        state = State.initial;
    }

    @Override
    public void mouseDragged(MouseEvent event) {
        if (event.isPrimaryButtonDown()) {
            double deltaX = event.getX() - lastX;
            double deltaY = event.getY() - lastY;
            switch (state) {
                case selection:
                    for (var line : selection.getSelectedSegments()) {
                        line.offset(deltaX, deltaY);
                    }
                    break;
                case selectionAtStart: {
                        segment.setStartX(segment.getStartX() + deltaX);
                        segment.setStartY(segment.getStartY() + deltaY);
                    }
                    break;
                case selectionAtEnd: {
                    segment.setEndX(segment.getEndX() + deltaX);
                    segment.setEndY(segment.getEndY() + deltaY);
                    }
                    break;
            }
            lastX = event.getX();
            lastY = event.getY();
        }
    }
}
