package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Bean de apoyo para poblar el combo de generos en formularioPelicula.jsp.
 * No lo pide explicitamente la guia como clase aparte, pero el paso 3.4
 * crea la tabla Genero y el formulario necesita listarlos.
 */
public class Genero {

    private int idGenero;
    private String nombreGenero;

    public Genero() {
    }

    public int getIdGenero() {
        return idGenero;
    }

    public void setIdGenero(int idGenero) {
        this.idGenero = idGenero;
    }

    public String getNombreGenero() {
        return nombreGenero;
    }

    public void setNombreGenero(String nombreGenero) {
        this.nombreGenero = nombreGenero;
    }

    public List<Genero> listar() {
        List<Genero> lista = new ArrayList<>();
        String sql = "SELECT idGenero, nombreGenero FROM Genero ORDER BY nombreGenero";
        try (Connection con = ConexionBD.getInstancia().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Genero g = new Genero();
                g.setIdGenero(rs.getInt("idGenero"));
                g.setNombreGenero(rs.getString("nombreGenero"));
                lista.add(g);
            }
        } catch (SQLException e) {
            System.out.println("Error listando generos: " + e.getMessage());
        }
        return lista;
    }
}
