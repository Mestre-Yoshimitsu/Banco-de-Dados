package informatica2b.locadora.controllers;

import informatica2b.locadora.main.ConfigBanco;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ExibirCarroController extends BaseController {

    @FXML
    private Label exibirCarroLabel;
    String exibirCarroSql = "select * from carro";

    @FXML
    public void initialize() throws SQLException {
        exibirCarro();
    }

    @FXML
    public void exibirCarro() throws SQLException {
        Connection conexao = ConfigBanco.getConnection();
        Statement statement = conexao.createStatement();
        ResultSet resultSet = statement.executeQuery(exibirCarroSql);

        while (resultSet.next()) {
            System.out.println(resultSet.getString("tipo"));

        }
        List<String> lines = List.of("Esportivo Espacial", "Esportivo", "Aviônico");
        StringBuilder sb = new StringBuilder();

        for (String line : lines) {
            if (sb.length() > 0) {
                sb.append("\n");
            }
            sb.append(line);
        }

        exibirCarroLabel.setText(sb.toString());

    }

    @FXML
    public void janelaPrincipal() throws IOException {
        mudarJanela("PrincipalView");
    }
}
