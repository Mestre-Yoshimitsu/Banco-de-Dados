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
    private TextField telefoneTextField;
    @FXML
    private TextField enderecoTextField;
    @FXML
    private TextField saldoTextField;

    @FXML
    public void criarCliente() throws IOException {
        try {
            if (nomeTextField.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Nome não pode ser vazio");
            }
            if (telefoneTextField.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Telefone não pode ser vazio");
            }
            if (enderecoTextField.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Endereco não pode ser vazio");
            }
            Double.parseDouble(saldoTextField.getText().trim());
            Cliente cliente = new Cliente(nomeTextField.getText().trim(), telefoneTextField.getText().trim(),
                    enderecoTextField.getText().trim(), Double.valueOf(saldoTextField.getText().trim()));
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
            comando.setString(2, cliente.getTelefone());
            comando.setString(3, cliente.getEndereco());
            comando.setDouble(4, cliente.getSaldo());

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
