package ensisa.graph;

import javafx.application.Platform;
import javafx.fxml.FXML;

public class MainController {

    @FXML
    private void quitMenuAction() {
        Platform.exit();
    }
    
    public MainController() {
    }

    public void initialize() {
    }
}
