package informatica2b.locadora.controllers;

import informatica2b.locadora.main.ConfigBanco;
import informatica2b.locadora.main.Launcher;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;

public class BaseController {
    @FXML
    public void voltar() throws IOException {
        Launcher.setRoot("PrincipalView");
    }
    @FXML
    public void mudarJanela(String fxml) throws IOException {
        Launcher.setRoot(fxml);
    }
    public Connection getConnection() throws SQLException {
        return ConfigBanco.getConnection();
    }
    public Statement getStatement() throws SQLException {
        var statement = getConnection().createStatement();
        return statement;
    }
    public ResultSet getResultSet(String query) throws SQLException {
        ResultSet resultSet = getStatement().executeQuery(query);
        return resultSet;
    }

    public Alert AlertErro(String titulo, String cabecalho, String conteudo) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setHeaderText(cabecalho);
        alert.setContentText(conteudo);
        return alert;
    }

    public Alert AlertInformacao(String titulo, String cabecalho, String conteudo) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(cabecalho);
        alert.setContentText(conteudo);
        return alert;
    }

    public Alert AlertConfirmacao(String titulo, String cabecalho, String conteudo) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(cabecalho);
        alert.setContentText(conteudo);
        return alert;
    }

}
