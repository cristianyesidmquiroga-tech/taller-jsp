package controlador;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Controlador de login (paso 3.29). Este es un ejercicio academico de la
 * guia GFPI-F-135: no hay tabla de usuarios, por lo que la validacion es
 * minima y NO debe usarse tal cual en un sistema real en produccion.
 */
@WebServlet(name = "ControladorLogin", urlPatterns = {"/ControladorLogin"})
public class ControladorLogin extends HttpServlet {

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

        String usuario = request.getParameter("usuario");
        String clave = request.getParameter("clave");

        if (usuario != null && usuario.equals("usuario") && clave != null && clave.equals("usuario1234")) {
            // Redireccion al formulario principal (formularioPelicula.jsp), via WEB-INF
            RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/formularioPelicula.jsp");
            rd.forward(request, response);
        } else {
            request.setAttribute("error", "Usuario o clave incorrectos");
            RequestDispatcher rd = request.getRequestDispatcher("/index.html");
            rd.forward(request, response);
        }
    }

    @Override
    public String getServletInfo() {
        return "Controlador de login";
    }
}
