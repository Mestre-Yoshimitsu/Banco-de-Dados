package informatica2b.locadora.controllers;

import informatica2b.locadora.main.ConfigBanco;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ExibirClienteController extends BaseController {

    @FXML
    private Label exibirClienteLabel;
    String exibirClienteSql = "select * from cliente";

    @FXML
    public void initialize() throws SQLException {
        exibirCliente();
    }

    @FXML
    public void exibirCliente() throws SQLException {
        Connection conexao = ConfigBanco.getConnection();
        Statement statement = conexao.createStatement();
        ResultSet resultSet = statement.executeQuery(exibirClienteSql);
        StringBuilder sb = new StringBuilder();

        while (resultSet.next()) {
            sb.append(resultSet.getString("id_cliente") + " | ");
            sb.append(resultSet.getString("nome") + " | ");
            sb.append(resultSet.getString("telefone") + " | ");
            sb.append(resultSet.getString("endereco") + " | ");
            sb.append(resultSet.getString("saldo") + "\n");
        }

        exibirClienteLabel.setText(sb.toString());
    }
}
