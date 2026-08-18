package modelo;

import java.sql.Connection;
import java.sql.SQLException;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

/**
 * Acceso a la base de datos via patron Singleton (paso 3.13 de la guia).
 * Usa el recurso JNDI jdbc/BDCine configurado en el Connection Pool de
 * GlassFish (DBCinePool), para tener un unico punto de acceso a la BD.
 */
public class ConexionBD {

    private static ConexionBD instancia;
    private DataSource dataSource;

    private ConexionBD() {
        try {
            InitialContext contexto = new InitialContext();
            dataSource = (DataSource) contexto.lookup("jdbc/BDCine");
        } catch (NamingException e) {
            System.out.println("Error localizando el recurso jdbc/BDCine: " + e.getMessage());
        }
    }

    public static ConexionBD getInstancia() {
        if (instancia == null) {
            instancia = new ConexionBD();
        }
        return instancia;
    }

    public Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }
}
