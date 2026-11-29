package informatica2b.locadora.controllers;

import informatica2b.locadora.main.Launcher;
import java.io.IOException;
import javafx.scene.control.Alert;

public class BaseController {
    
    public void mudarJanela(String fxml) throws IOException {
        Launcher.setRoot(fxml);
    }

    public Alert AlertErro(String titulo, String cabecalho, String conteudo) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setHeaderText(cabecalho);
        alert.setContentText(conteudo);
        return alert;
    }

    public Alert AlertInformacao(String titulo, String cabecalho, String conteudo) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(cabecalho);
        alert.setContentText(conteudo);
        return alert;
    }

    public Alert AlertConfirmacao(String titulo, String cabecalho, String conteudo) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(cabecalho);
        alert.setContentText(conteudo);
        return alert;
    }

}
