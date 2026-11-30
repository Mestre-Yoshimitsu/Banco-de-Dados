package informatica2b.locadora.controllers;

import informatica2b.locadora.main.Cliente;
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

public class ClienteController extends BaseController {

    @FXML
    private TextField nomeTextField;
    @FXML
    private TextField emailTextField;
    @FXML
    private TextField telefoneTextField;
    @FXML
    private TextField enderecoTextField;
    @FXML
    private TextField cnhTextField;
    @FXML
    private TextField cartaoTextField;
    @FXML
    private TextField cpfTextField;

    @FXML
    public void criarCliente() throws IOException {
        try {
            if (nomeTextField.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Nome não pode ser vazio");
            }
            if (emailTextField.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Email não pode ser vazio");
            }
            if (telefoneTextField.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Telefone não pode ser vazio");
            }
            if (enderecoTextField.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Telefone não pode ser vazio");
            }
            if (cnhTextField.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Telefone não pode ser vazio");
            }
            if (cartaoTextField.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Telefone não pode ser vazio");
            }
            if (cpfTextField.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Telefone não pode ser vazio");
            }

            Cliente cliente = new Cliente(nomeTextField.getText().trim(), emailTextField.getText().trim(),
                    telefoneTextField.getText().trim(), enderecoTextField.getText().trim(),
                    cnhTextField.getText().trim(), cartaoTextField.getText().trim(),
                    cpfTextField.getText().trim());
            cadastrarCliente(cliente);

        } catch (IllegalArgumentException e) {
            AlertErro("Erro!", "Falha ao executar o comando", e.getMessage()).showAndWait();
        }
    }

    @FXML
    private void cadastrarCliente(Cliente cliente) throws IOException {
        try {
            Connection Conexao = ConfigBanco.getConnection();

            Path scriptPath = Paths.get("sql", "cadastrarCliente.sql");
            String sqlContent = Files.readString(scriptPath, StandardCharsets.UTF_8);
            PreparedStatement comando = Conexao.prepareStatement(sqlContent);
            comando.setString(1, cliente.getNome());
            comando.setString(2, cliente.getEmail());
            comando.setString(3, cliente.getTelefone());
            comando.setString(4, cliente.getEndereco());
            comando.setString(5, cliente.getCnh());
            comando.setString(6, cliente.getCartao());
            comando.setString(7, cliente.getCpf());

            comando.executeUpdate();

            AlertInformacao("Sucesso", "O comando foi executado com sucesso", "Cliente cadastrado com sucesso!").show();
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
