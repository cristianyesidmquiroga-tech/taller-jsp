package controlador;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Controlador de navegabilidad (paso 3.26-3.27). Todo lo que esta dentro
 * de WEB-INF solo es accesible mediante RequestDispatcher.forward(),
 * por eso el menu (menu.jspf) enlaza siempre a este servlet.
 */
@WebServlet(name = "ControladorMenu", urlPatterns = {"/ControladorMenu"})
public class ControladorMenu extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String opcion = request.getParameter("opcion");
        String destino;

        switch (opcion == null ? "" : opcion) {
            case "peliculas":
                destino = "/WEB-INF/formularioPelicula.jsp";
                break;
            default:
                destino = "/WEB-INF/formularioPelicula.jsp";
                break;
        }

        RequestDispatcher rd = request.getRequestDispatcher(destino);
        rd.forward(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Controlador de navegabilidad del menu";
    }
}
