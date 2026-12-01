package informatica2b.locadora.controllers;

import informatica2b.locadora.main.ConfigBanco;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ExibirAluguelController extends BaseController{
    @FXML
    private Label exibirAluguelLabel;
    String exibirAluguelSql = "select * from aluguel where status_aluguel = true";

    @FXML
    public void initialize() throws SQLException {
        exibirAluguel();
    }

    @FXML
    public void exibirAluguel() throws SQLException {
        Connection conexao = ConfigBanco.getConnection();
        Statement statement = conexao.createStatement();
        ResultSet resultSet = statement.executeQuery(exibirAluguelSql);
        StringBuilder sb = new StringBuilder();

        while (resultSet.next()) {
            sb.append(resultSet.getString("id_aluguel") + " | ");
            sb.append(resultSet.getString("quantidade_de_dias") + " | ");
            sb.append(resultSet.getString("valor_total") + " | ");
            sb.append(resultSet.getString("quilometros_percorridos") + "km | ");
            sb.append(resultSet.getString("id_cliente") + " | ");
            sb.append(resultSet.getString("id_carro") + "\n");
        }

        exibirAluguelLabel.setText(sb.toString());

    }
}
