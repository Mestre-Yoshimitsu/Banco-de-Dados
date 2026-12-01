package informatica2b.locadora.controllers;

import java.io.IOException;
import javafx.fxml.FXML;

public class PrincipalController extends BaseController {

    @FXML
    public void janelaCarro() throws IOException {
        mudarJanela("CarroView");
    }

    @FXML
    public void janelaExibirCarro() throws IOException {
        mudarJanela("ExibirCarroView");
    }
    @FXML
    public void janelaCliente() throws IOException {
        mudarJanela("ClienteView");
    }
    @FXML
    public void janelaAluguel() throws IOException {
        mudarJanela("AluguelView");
    }
    @FXML
    public void janelaExibirCliente() throws IOException {
        mudarJanela("ExibirClienteView");
    }
    @FXML
    public void janelaExibirAluguel() throws IOException {
        mudarJanela("ExibirAluguelView");
    }
    @FXML
    public void janelaEncerrarAluguel() throws IOException {
        mudarJanela("EncerrarAluguelView");
    }
}
