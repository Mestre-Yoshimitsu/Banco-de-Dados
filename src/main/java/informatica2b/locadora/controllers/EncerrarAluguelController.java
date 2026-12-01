package informatica2b.locadora.controllers;

import informatica2b.locadora.main.ConfigBanco;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class EncerrarAluguelController extends BaseController{
    @FXML
    private TextField idAluguelTextField;
    @FXML
    private void encerrarAluguel() {
        try {
            Connection Conexao = ConfigBanco.getConnection();
            String script = "update aluguel set status_aluguel = false where id_aluguel = ?";
            String scriptSelect = "select id_carro from aluguel where id_aluguel = ?";
            String stringScriptUpdateCarro = "update carro set disponivel = true where id_carro = ?";
            PreparedStatement scriptUpdateAluguel = Conexao.prepareStatement(script);
            PreparedStatement scriptSelectID = Conexao.prepareStatement(scriptSelect);
            PreparedStatement scriptUpdateCarro = Conexao.prepareStatement(stringScriptUpdateCarro);
            scriptUpdateAluguel.setInt(1, Integer.parseInt(idAluguelTextField.getText()));
            scriptSelectID.setInt(1, Integer.parseInt(idAluguelTextField.getText()));
            
            ResultSet resultSet = scriptSelectID.executeQuery();
            int idCarro = 0;
            while (resultSet.next()) {
                idCarro = Integer.parseInt(resultSet.getString("id_carro"));
            }
            scriptUpdateCarro.setInt(1, idCarro);
            scriptUpdateAluguel.executeUpdate();
            scriptUpdateCarro.executeUpdate();
            AlertInformacao("Sucesso", "O comando foi executado com sucesso", "Aluguel devolvido com sucesso!").show();

        } catch (SQLException e) {

            AlertErro("Erro!", "Falha ao executar o comando", e.getMessage()).showAndWait();

        }
    }
}
