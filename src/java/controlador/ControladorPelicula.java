package controlador;

import java.io.IOException;
import java.time.LocalDate;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import modelo.Pelicula;

/**
 * Controlador de peliculas (paso 3.24-3.25). Captura los campos del
 * formulario, los convierte al tipo correcto y ejecuta la accion
 * (insertar / modificar / eliminar) sobre el bean Pelicula.
 */
@WebServlet(name = "ControladorPelicula", urlPatterns = {"/ControladorPelicula"})
public class ControladorPelicula extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Captura de variables que vienen del formulario (linea 75 en la guia original)
        String accion = request.getParameter("accion");
        String idPeliculaStr = request.getParameter("idPelicula");
        String titulo = request.getParameter("tituloPelicula");
        String fechaStr = request.getParameter("fechaEstreno");
        String generoStr = request.getParameter("generoPelicula");
        String precioStr = request.getParameter("precioPelicula");

        // Conversion de String al tipo de dato correcto (int, Float, LocalDate)
        int idPelicula = (idPeliculaStr != null && !idPeliculaStr.isEmpty())
                ? Integer.parseInt(idPeliculaStr) : 0;
        int generoPelicula = (generoStr != null && !generoStr.isEmpty())
                ? Integer.parseInt(generoStr) : 0;
        float precioPelicula = (precioStr != null && !precioStr.isEmpty())
                ? Float.parseFloat(precioStr) : 0f;
        LocalDate fechaEstreno = (fechaStr != null && !fechaStr.isEmpty())
                ? LocalDate.parse(fechaStr) : null;

        // Creamos la pelicula con los datos capturados
        Pelicula pelicula = new Pelicula();
        pelicula.setIdPelicula(idPelicula);
        pelicula.setTituloPelicula(titulo);
        pelicula.setFechaEstreno(fechaEstreno);
        pelicula.setGeneroPelicula(generoPelicula);
        pelicula.setPrecioPelicula(precioPelicula);

        // Con el switch conmutamos la accion al metodo experto correspondiente
        switch (accion == null ? "" : accion) {
            case "insertar":
                pelicula.insertar();
                break;
            case "modificar":
                pelicula.modificar();
                break;
            case "eliminar":
                pelicula.eliminar(idPelicula);
                break;
            default:
                break;
        }

        // Redirigimos al formulario del controlador
        response.sendRedirect("ControladorMenu?opcion=peliculas");
    }

    private void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("WEB-INF/formularioPelicula.jsp").forward(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Controlador CRUD de peliculas";
    }
}
