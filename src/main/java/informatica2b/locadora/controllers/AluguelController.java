package informatica2b.locadora.controllers;


import informatica2b.locadora.main.Aluguel;
import informatica2b.locadora.main.ConfigBanco;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class AluguelController extends BaseController {
    @FXML
    private TextField diaInicialTextField;
    @FXML
    private TextField diaFinalTextField;
    @FXML
    private TextField quilometragemITextField;
    @FXML
    private TextField quilometragemFTextField;
    @FXML
    private TextField idCarroTextField;
    @FXML
    private TextField idClienteTextField;
    @FXML
    private void criarAluguel() throws IOException {
        try {
            if (diaInicialTextField.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Nome não pode ser vazio");
            }
            if (diaFinalTextField.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Email não pode ser vazio");
            }
            if (quilometragemITextField.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Telefone não pode ser vazio");
            }
            if (quilometragemFTextField.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Telefone não pode ser vazio");
            }
            Integer.parseInt(idCarroTextField.getText().trim());
            Integer.parseInt(idClienteTextField.getText().trim());

            Aluguel aluguel = new Aluguel(diaInicialTextField.getText().trim(),
                                           diaFinalTextField.getText().trim(),
                                            Integer.parseInt(quilometragemITextField.getText().trim()),
                                            Integer.parseInt(quilometragemFTextField.getText().trim()),
                                            Integer.parseInt(idCarroTextField.getText().trim()),
                                            Integer.parseInt(idClienteTextField.getText().trim()));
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
            PreparedStatement comando = Conexao.prepareStatement(sqlContent);
            Date diaInicial = Date.valueOf(aluguel.getDiaInicial());
            Date diaFinal = Date.valueOf(aluguel.getDiaFinal());
            comando.setDate(1, diaInicial);
            comando.setDate(2, diaFinal);
            comando.setInt(3, aluguel.getQuilometragemInicial());
            comando.setInt(4, aluguel.getQuilometragemFinal());
            comando.setInt(5, aluguel.getIdCliente());
            comando.setInt(6, aluguel.getIdCarro());
            comando.executeUpdate();
            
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

