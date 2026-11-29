
package informatica2b.locadora.main;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AtualizarBanco {
    public static void atualizarBanco(String update, String parametro1, String parametro2) throws SQLException {
        PreparedStatement script = ConfigBanco.getConnection().prepareStatement(update);
        script.setString(1, parametro1);
        script.setString(2, parametro2);
        script.execute();
        
    }
}
