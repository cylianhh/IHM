package ensisa.graph;

import ensisa.graph.model.Document;
import javafx.application.Platform;
import javafx.fxml.FXML;

public class MainController {
    private final Document document;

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
