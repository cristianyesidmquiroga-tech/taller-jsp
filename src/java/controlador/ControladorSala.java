package controlador;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import modelo.Sala;

/**
 * Controlador CRUD de salas (tercera tabla del ejercicio).
 */
@WebServlet(name = "ControladorSala", urlPatterns = {"/ControladorSala"})
public class ControladorSala extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        String idSalaStr = request.getParameter("idSala");
        String nombreSala = request.getParameter("nombreSala");
        String capacidadStr = request.getParameter("capacidadSala");

        int idSala = (idSalaStr != null && !idSalaStr.isEmpty()) ? Integer.parseInt(idSalaStr) : 0;
        int capacidadSala = (capacidadStr != null && !capacidadStr.isEmpty()) ? Integer.parseInt(capacidadStr) : 0;

        Sala sala = new Sala();
        sala.setIdSala(idSala);
        sala.setNombreSala(nombreSala);
        sala.setCapacidadSala(capacidadSala);

        switch (accion == null ? "" : accion) {
            case "insertar":
                sala.insertar();
                break;
            case "eliminar":
                sala.eliminar(idSala);
                break;
            default:
                break;
        }

        response.sendRedirect("ControladorMenu?opcion=peliculas");
    }

    @Override
    public String getServletInfo() {
        return "Controlador CRUD de salas";
    }
}
