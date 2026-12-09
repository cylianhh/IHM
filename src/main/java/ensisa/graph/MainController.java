package ensisa.graph;

import ensisa.graph.model.Document;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.layout.BorderPane;

public class MainController {
    private final Document document;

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
    }
}
