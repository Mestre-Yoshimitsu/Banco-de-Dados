package informatica2b.locadora.controllers;

import informatica2b.locadora.main.ConfigBanco;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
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
        StringBuilder sb = new StringBuilder();

        while (resultSet.next()) {
            sb.append(resultSet.getString("id_carro") + " | ");
            sb.append(resultSet.getString("modelo") + " | ");
            sb.append(resultSet.getString("marca") + " | ");
            sb.append(resultSet.getString("quilometragem") + "km | ");
            sb.append(resultSet.getString("valor_diaria") + "\n");
        }

        exibirCarroLabel.setText(sb.toString());

    }

    @FXML
    public void janelaPrincipal() throws IOException {
        mudarJanela("PrincipalView");
    }
}
