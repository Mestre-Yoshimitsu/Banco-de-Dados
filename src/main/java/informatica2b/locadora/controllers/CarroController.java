package informatica2b.locadora.controllers;

import informatica2b.locadora.main.Carro;
import informatica2b.locadora.main.ConfigBanco;
import java.io.IOException;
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
    private TextField tipoTextField;
    @FXML
    private TextField quilometragemTextField;
    @FXML
    private TextField anoTextField;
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
            if (tipoTextField.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Tipo não pode ser vazio");
            }
            Integer.parseInt(quilometragemTextField.getText().trim());
            Integer.parseInt(anoTextField.getText().trim());
            if (placaTextField.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Placa não pode ser vazio");
            }
            Double.parseDouble(valorTextField.getText().trim());
            Carro carro = new Carro(modeloTextField.getText(), marcaTextField.getText(), 
                    tipoTextField.getText(), Integer.parseInt(quilometragemTextField.getText()), 
                    Integer.parseInt(anoTextField.getText().trim()), placaTextField.getText(), 
                    Double.parseDouble(valorTextField.getText().trim()));
            cadastrarCarro(carro);

        } catch (IllegalArgumentException e) {
            AlertErro("Erro!", "Falha ao executar o comando", e.getMessage()).showAndWait();
        }
    }

    public void cadastrarCarro(Carro carro) throws IOException {

        String sqlScript = """
            INSERT INTO carro
            (placa, marca, modelo, ano, valor_diaria, tipo, quilometragem)
            VALUES (?, ?, ?, ?,?,?,?)
        """;

        try (
                Connection Conexao = ConfigBanco.getConnection(); PreparedStatement comando = Conexao.prepareStatement(sqlScript)) {

            comando.setString(1, carro.getPlaca());
            comando.setString(2, carro.getMarca());
            comando.setString(3, carro.getModelo());
            comando.setInt(4, carro.getAno());
            comando.setDouble(5, carro.getValorDiaria());
            comando.setString(6, carro.getTipo());
            comando.setInt(7, carro.getQuilometragem());
            

            comando.executeUpdate();

            AlertInformacao("Sucesso", "O comando foi executado com sucesso", "Carro cadastrado com sucesso!").show();
            mudarJanela("PrincipalView");

        } catch (SQLException e) {

            AlertErro("Erro!", "Falha ao executar o comando", e.getMessage()).showAndWait();

        }
    }
    @FXML
    public void voltar() throws IOException{
        mudarJanela("PrincipalView");
    }

}
