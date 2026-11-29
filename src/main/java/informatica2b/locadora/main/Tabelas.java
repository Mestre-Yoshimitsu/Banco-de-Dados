package informatica2b.locadora.main;

import informatica2b.locadora.controllers.BaseController;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Tabelas extends BaseController {

    private static Tabelas tabela = new Tabelas();

    public static Tabelas getTabela() {
        return tabela;
    }

    public void executarScript() throws IOException, SQLException {

        try {
            Path scriptPath = Paths.get("sql", "tabelas.sql");
            String sqlContent = Files.readString(scriptPath, StandardCharsets.UTF_8);
            Connection conexao = ConfigBanco.getConnection();
            Statement scriptStatement = conexao.createStatement();
            scriptStatement.executeUpdate(sqlContent);
            AlertInformacao("Sucesso", "O comando foi executado com sucesso", "Script executado com sucesso!").show();

        } catch (IOException | SQLException e) {
            AlertErro("Erro!", "Falha ao executar o comando", e.getMessage()).showAndWait();
        }
    }

}
