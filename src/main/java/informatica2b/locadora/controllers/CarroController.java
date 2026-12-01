package informatica2b.locadora.controllers;

import informatica2b.locadora.main.Carro;
import informatica2b.locadora.main.ConfigBanco;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class CarroController extends BaseController {

    @FXML
    private TextField modeloTextField;
    @FXML
    private TextField marcaTextField;
    @FXML
    private TextField quilometragemTextField;
    @FXML
    private TextField placaTextField;
    @FXML
    private TextField valorTextField;

    @FXML
    public void criarCarro() throws IOException {
        try {
            if (modeloTextField.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Modelo não pode ser vazio");
            }
            if (marcaTextField.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Marca não pode ser vazio");
            }
            Integer.parseInt(quilometragemTextField.getText().trim());
            if (placaTextField.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Placa não pode ser vazio");
            }
            Double.parseDouble(valorTextField.getText().trim());
            Carro carro = new Carro(modeloTextField.getText(), marcaTextField.getText(),
                    Integer.parseInt(quilometragemTextField.getText()),
                    placaTextField.getText(),
                    Double.parseDouble(valorTextField.getText().trim()));
            cadastrarCarro(carro);

        } catch (IllegalArgumentException e) {
            AlertErro("Erro!", "Falha ao executar o comando", e.getMessage()).showAndWait();
        }
    }

    public void cadastrarCarro(Carro carro) throws IOException {

        try{
            Path scriptPath = Paths.get("sql", "cadastrarCarro.sql");
            String sqlContent = Files.readString(scriptPath, StandardCharsets.UTF_8);
            Connection Conexao = ConfigBanco.getConnection();
            PreparedStatement comando = Conexao.prepareStatement(sqlContent);
            comando.setString(1, carro.getPlaca());
            comando.setString(2, carro.getMarca());
            comando.setString(3, carro.getModelo());
            comando.setDouble(4, carro.getValorDiaria());
            comando.setInt(5, carro.getQuilometragem());

            comando.executeUpdate();

            AlertInformacao("Sucesso", "O comando foi executado com sucesso", "Carro cadastrado com sucesso!").show();
            mudarJanela("PrincipalView");

        } catch (SQLException e) {

            AlertErro("Erro!", "Falha ao executar o comando", e.getMessage()).showAndWait();

        }
    }

    @FXML
    public void voltar() throws IOException {
        mudarJanela("PrincipalView");
    }

}
