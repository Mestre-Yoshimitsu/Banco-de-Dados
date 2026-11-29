package informatica2b.locadora.controllers;

import informatica2b.locadora.main.ConfigBanco;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ExibirCarroController extends BaseController {

    @FXML
    private Label exibirCarroLabel;
    String exibirCarroSql = "select * from carro where disponivel = true";

    @FXML
    public void initialize() throws SQLException {
        exibirCarro();
    }

    @FXML
    public void exibirCarro() throws SQLException {
        Connection conexao = ConfigBanco.getConnection();
        Statement statement = conexao.createStatement();
        ResultSet resultSet = statement.executeQuery(exibirCarroSql);
        List<String> linhas = new ArrayList<>();
        while (resultSet.next()) {
            linhas.add(resultSet.getString("id_carro"));
            linhas.add(resultSet.getString("modelo"));
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < linhas.size(); i++) {
            if(i%2 == 1) {
                sb.append(linhas.get(i));
                continue;
            }
            else if (!sb.isEmpty()) {
                sb.append("\n");
            }
            sb.append(linhas.get(i) + " ");
        }

        exibirCarroLabel.setText(sb.toString());

    }

    @FXML
    public void janelaPrincipal() throws IOException {
        mudarJanela("PrincipalView");
    }
}
