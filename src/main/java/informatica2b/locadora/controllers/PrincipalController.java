package informatica2b.locadora.controllers;

import java.io.IOException;
import javafx.fxml.FXML;

public class PrincipalController extends BaseController{
    @FXML
    public void janelaCarro() throws IOException {
        mudarJanela("CarroView");
    }
}
