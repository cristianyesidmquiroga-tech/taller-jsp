package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Bean Sala (tercera tabla del ejercicio) con CRUD basico,
 * siguiendo el mismo patron que Pelicula.java.
 */
public class Sala {

    private int idSala;
    private String nombreSala;
    private int capacidadSala;

    public Sala() {
    }

    public int getIdSala() {
        return idSala;
    }

    public void setIdSala(int idSala) {
        this.idSala = idSala;
    }

    public String getNombreSala() {
        return nombreSala;
    }

    public void setNombreSala(String nombreSala) {
        this.nombreSala = nombreSala;
    }

    public int getCapacidadSala() {
        return capacidadSala;
    }

    public void setCapacidadSala(int capacidadSala) {
        this.capacidadSala = capacidadSala;
    }

    public List<Sala> listar() {
        List<Sala> lista = new ArrayList<>();
        String sql = "SELECT idSala, nombreSala, capacidadSala FROM Sala ORDER BY idSala";
        try (Connection con = ConexionBD.getInstancia().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Sala s = new Sala();
                s.setIdSala(rs.getInt("idSala"));
                s.setNombreSala(rs.getString("nombreSala"));
                s.setCapacidadSala(rs.getInt("capacidadSala"));
                lista.add(s);
            }
        } catch (SQLException e) {
            System.out.println("Error listando salas: " + e.getMessage());
        }
        return lista;
    }

    public boolean insertar() {
        String sql = "INSERT INTO Sala (nombreSala, capacidadSala) VALUES (?, ?)";
        try (Connection con = ConexionBD.getInstancia().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombreSala);
            ps.setInt(2, capacidadSala);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error insertando sala: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM Sala WHERE idSala = ?";
        try (Connection con = ConexionBD.getInstancia().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error eliminando sala: " + e.getMessage());
            return false;
        }
    }
}
