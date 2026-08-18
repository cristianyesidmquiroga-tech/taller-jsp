<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<jsp:useBean id="unaPelicula" class="modelo.Pelicula" scope="page"/>
<jsp:useBean id="unGenero" class="modelo.Genero" scope="page"/>
<jsp:useBean id="unaSala" class="modelo.Sala" scope="page"/>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Cine - Peliculas</title>
    </head>
    <body>
        <%@ include file="jspf/menu.jspf" %>

        <h1>Listado de peliculas</h1>
        <table border="1">
            <tr>
                <th>Titulo</th>
                <th>Fecha de estreno</th>
                <th>Genero</th>
                <th>Precio</th>
                <th>Acciones</th>
            </tr>
            <c:forEach var="laPelicula" items="${unaPelicula.listar(1)}">
                <tr>
                    <td>${laPelicula.tituloPelicula}</td>
                    <td>${laPelicula.fechaEstreno}</td>
                    <td>${laPelicula.generoPelicula}</td>
                    <td>${laPelicula.precioPelicula}</td>
                    <td>
                        <form action="ControladorPelicula" method="post" style="display:inline">
                            <input type="hidden" name="accion" value="eliminar"/>
                            <input type="hidden" name="idPelicula" value="${laPelicula.idPelicula}"/>
                            <button type="submit">Eliminar</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>

        <h2>Insertar pelicula</h2>
        <form action="ControladorPelicula" method="post">
            <input type="hidden" name="accion" value="insertar"/>
            Titulo: <input type="text" name="tituloPelicula" required/><br/>
            Fecha de estreno: <input type="date" name="fechaEstreno"/><br/>
            Genero:
            <select name="generoPelicula">
                <c:forEach var="elGenero" items="${unGenero.listar()}">
                    <option value="${elGenero.idGenero}">${elGenero.nombreGenero}</option>
                </c:forEach>
            </select><br/>
            Precio: <input type="number" step="0.01" name="precioPelicula"/><br/>
            <button type="submit">Guardar</button>
        </form>

        <h2>Modificar pelicula</h2>
        <form action="ControladorPelicula" method="post">
            <input type="hidden" name="accion" value="modificar"/>
            Id pelicula: <input type="number" name="idPelicula" required/><br/>
            Titulo: <input type="text" name="tituloPelicula" required/><br/>
            Fecha de estreno: <input type="date" name="fechaEstreno"/><br/>
            Genero:
            <select name="generoPelicula">
                <c:forEach var="elGenero" items="${unGenero.listar()}">
                    <option value="${elGenero.idGenero}">${elGenero.nombreGenero}</option>
                </c:forEach>
            </select><br/>
            Precio: <input type="number" step="0.01" name="precioPelicula"/><br/>
            <button type="submit">Actualizar</button>
        </form>

        <h1>Listado de salas</h1>
        <table border="1">
            <tr>
                <th>Nombre</th>
                <th>Capacidad</th>
                <th>Acciones</th>
            </tr>
            <c:forEach var="laSala" items="${unaSala.listar()}">
                <tr>
                    <td>${laSala.nombreSala}</td>
                    <td>${laSala.capacidadSala}</td>
                    <td>
                        <form action="ControladorSala" method="post" style="display:inline">
                            <input type="hidden" name="accion" value="eliminar"/>
                            <input type="hidden" name="idSala" value="${laSala.idSala}"/>
                            <button type="submit">Eliminar</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>

        <h2>Insertar sala</h2>
        <form action="ControladorSala" method="post">
            <input type="hidden" name="accion" value="insertar"/>
            Nombre: <input type="text" name="nombreSala" required/><br/>
            Capacidad: <input type="number" name="capacidadSala" required/><br/>
            <button type="submit">Guardar</button>
        </form>
    </body>
</html>
