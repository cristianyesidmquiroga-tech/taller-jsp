package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Bean Pelicula (paso 3.14) con los campos de la tabla Pelicula,
 * y los metodos CRUD listar/insertar/modificar/eliminar/cantidadPaginas
 * (pasos 3.15 a 3.19).
 */
public class Pelicula {

    private static final int REGISTROS_POR_PAGINA = 5;

    private int idPelicula;
    private String tituloPelicula;
    private LocalDate fechaEstreno;
    private int generoPelicula;
    private float precioPelicula;

    public Pelicula() {
    }

    public int getIdPelicula() {
        return idPelicula;
    }

    public void setIdPelicula(int idPelicula) {
        this.idPelicula = idPelicula;
    }

    public String getTituloPelicula() {
        return tituloPelicula;
    }

    public void setTituloPelicula(String tituloPelicula) {
        this.tituloPelicula = tituloPelicula;
    }

    public LocalDate getFechaEstreno() {
        return fechaEstreno;
    }

    public void setFechaEstreno(LocalDate fechaEstreno) {
        this.fechaEstreno = fechaEstreno;
    }

    public int getGeneroPelicula() {
        return generoPelicula;
    }

    public void setGeneroPelicula(int generoPelicula) {
        this.generoPelicula = generoPelicula;
    }

    public float getPrecioPelicula() {
        return precioPelicula;
    }

    public void setPrecioPelicula(float precioPelicula) {
        this.precioPelicula = precioPelicula;
    }

    /** Paso 3.15: lista las peliculas de una pagina dada (para el foreach del jsp). */
    public List<Pelicula> listar(int pagina) {
        List<Pelicula> lista = new ArrayList<>();
        String sql = "SELECT idPelicula, tituloPelicula, fechaEstreno, generoPelicula, precioPelicula "
                + "FROM Pelicula ORDER BY idPelicula LIMIT ? OFFSET ?";
        int offset = (pagina - 1) * REGISTROS_POR_PAGINA;

        try (Connection con = ConexionBD.getInstancia().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, REGISTROS_POR_PAGINA);
            ps.setInt(2, offset);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Pelicula p = new Pelicula();
                    p.setIdPelicula(rs.getInt("idPelicula"));
                    p.setTituloPelicula(rs.getString("tituloPelicula"));
                    if (rs.getDate("fechaEstreno") != null) {
                        p.setFechaEstreno(rs.getDate("fechaEstreno").toLocalDate());
                    }
                    p.setGeneroPelicula(rs.getInt("generoPelicula"));
                    p.setPrecioPelicula(rs.getFloat("precioPelicula"));
                    lista.add(p);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error listando peliculas: " + e.getMessage());
        }
        return lista;
    }

    /** Paso 3.16: inserta la pelicula actual en la base de datos. */
    public boolean insertar() {
        String sql = "INSERT INTO Pelicula (tituloPelicula, fechaEstreno, generoPelicula, precioPelicula) "
                + "VALUES (?, ?, ?, ?)";
        try (Connection con = ConexionBD.getInstancia().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, tituloPelicula);
            ps.setDate(2, fechaEstreno != null ? java.sql.Date.valueOf(fechaEstreno) : null);
            ps.setInt(3, generoPelicula);
            ps.setFloat(4, precioPelicula);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error insertando pelicula: " + e.getMessage());
            return false;
        }
    }

    /** Paso 3.17: modifica la pelicula identificada por idPelicula. */
    public boolean modificar() {
        String sql = "UPDATE Pelicula SET tituloPelicula = ?, fechaEstreno = ?, "
                + "generoPelicula = ?, precioPelicula = ? WHERE idPelicula = ?";
        try (Connection con = ConexionBD.getInstancia().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, tituloPelicula);
            ps.setDate(2, fechaEstreno != null ? java.sql.Date.valueOf(fechaEstreno) : null);
            ps.setInt(3, generoPelicula);
            ps.setFloat(4, precioPelicula);
            ps.setInt(5, idPelicula);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error modificando pelicula: " + e.getMessage());
            return false;
        }
    }

    /** Paso 3.18: elimina la pelicula con el id dado. */
    public boolean eliminar(int id) {
        String sql = "DELETE FROM Pelicula WHERE idPelicula = ?";
        try (Connection con = ConexionBD.getInstancia().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error eliminando pelicula: " + e.getMessage());
            return false;
        }
    }

    /** Paso 3.19: calcula cuantas paginas hay segun REGISTROS_POR_PAGINA. */
    public int cantidadPaginas() {
        String sql = "SELECT COUNT(*) AS total FROM Pelicula";
        try (Connection con = ConexionBD.getInstancia().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                int total = rs.getInt("total");
                return (int) Math.ceil((double) total / REGISTROS_POR_PAGINA);
            }
        } catch (SQLException e) {
            System.out.println("Error calculando cantidad de paginas: " + e.getMessage());
        }
        return 1;
    }
}
