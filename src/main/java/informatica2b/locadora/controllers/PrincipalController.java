package informatica2b.locadora.controllers;

import informatica2b.locadora.main.Launcher;
import informatica2b.locadora.main.ConfigBanco;
import informatica2b.locadora.main.Tabelas;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class PrincipalController extends BaseController {

    @FXML
    private TextField urlTextField;
    @FXML
    private TextField usernameTextField;
    @FXML
    private TextField passwordTextField;
    
    @FXML
    private void conectar() throws IOException {
        ConfigBanco.setUrl(urlTextField.getText());
        ConfigBanco.setUsername(usernameTextField.getText());
        ConfigBanco.setPassword(passwordTextField.getText());
        try {
            Connection conexao = ConfigBanco.getConnection();
            Tabelas.getTabela().executarScript();
            Launcher.setRoot("CarroView");
        } catch (SQLException e) {
            AlertErro("Erro!", "Erro ao conectar ao banco de dados", e.getMessage()).showAndWait();
        }
    }
}
