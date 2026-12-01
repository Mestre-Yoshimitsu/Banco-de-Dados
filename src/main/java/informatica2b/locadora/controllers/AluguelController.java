package informatica2b.locadora.controllers;

import informatica2b.locadora.main.Aluguel;
import informatica2b.locadora.main.ConfigBanco;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class AluguelController extends BaseController {

    @FXML
    private TextField diasTextField;
    @FXML
    private TextField quilometrosTextField;
    @FXML
    private TextField idCarroTextField;
    @FXML
    private TextField idClienteTextField;

    @FXML
    private void criarAluguel() throws IOException {
        try {
            Integer.parseInt(diasTextField.getText().trim());
            Integer.parseInt(quilometrosTextField.getText().trim());
            Integer.parseInt(idCarroTextField.getText().trim());
            Integer.parseInt(idClienteTextField.getText().trim());

            Aluguel aluguel = new Aluguel(Integer.parseInt(diasTextField.getText().trim()), Integer.parseInt(quilometrosTextField.getText().trim()),
                    Integer.parseInt(idCarroTextField.getText().trim()), Integer.parseInt(idClienteTextField.getText().trim()));
            cadastrarAluguel(aluguel);

        } catch (IllegalArgumentException e) {
            AlertErro("Erro!", "Falha ao executar o comando", e.getMessage()).showAndWait();
        }
    }

    @FXML
    private void cadastrarAluguel(Aluguel aluguel) throws IOException {
        try {
            Connection Conexao = ConfigBanco.getConnection();

            Path scriptPath = Paths.get("sql", "cadastrarAluguel.sql");
            String sqlContent = Files.readString(scriptPath, StandardCharsets.UTF_8);
            PreparedStatement scriptAluguel = Conexao.prepareStatement(sqlContent);
            String script = "SELECT * from carro where id_carro = ?";
            PreparedStatement scriptValor = Conexao.prepareStatement(script);
            scriptValor.setInt(1, aluguel.getIdCarro());
            ResultSet resultSet = scriptValor.executeQuery();
            double valorTotal = 0;
            while (resultSet.next()) {
                valorTotal = Double.parseDouble(resultSet.getString("valor_diaria")) * aluguel.getQuantidadeDias();
            }
            scriptAluguel.setInt(1, aluguel.getQuantidadeDias());
            scriptAluguel.setDouble(2, valorTotal);
            scriptAluguel.setInt(3, aluguel.getQuilometros());
            scriptAluguel.setInt(4, aluguel.getIdCliente());
            scriptAluguel.setInt(5, aluguel.getIdCarro());
            scriptAluguel.executeUpdate();

            AlertInformacao("Sucesso", "O comando foi executado com sucesso", "Aluguel cadastrado com sucesso!").show();
            mudarJanela("PrincipalView");

        } catch (SQLException e) {

            AlertErro("Erro!", "Falha ao executar o comando", e.getMessage()).showAndWait();

        }

    }

    @FXML
    private void voltar() throws IOException {
        mudarJanela("PrincipalView");
    }
}
