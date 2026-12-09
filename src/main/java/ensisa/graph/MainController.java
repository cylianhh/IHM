package ensisa.graph;

import ensisa.graph.model.Document;
import ensisa.graph.view.DrawingSurface;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.layout.BorderPane;

public class MainController {
    private final Document document;
    private DrawingSurface surface;

    @FXML
    public BorderPane rootPane;

    @FXML
    private void quitMenuAction() {
        Platform.exit();
    }

    public MainController() {
        document = new Document();
    }
    public Document getDocument() { return document; }

    public void initialize() {
        surface = new DrawingSurface(document);
        rootPane.setCenter(surface);
    }
}
