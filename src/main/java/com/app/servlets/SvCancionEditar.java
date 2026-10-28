
package com.app.servlets;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import com.app.logica.Cancion;
import com.app.logica.ControladoraLogica;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/SvCancionEditar")
public class SvCancionEditar extends HttpServlet {

    private final ControladoraLogica controladora = new ControladoraLogica();

    // GET: buscar la canción y mostrar el formulario de edición.
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            Cancion cancion = controladora.BuscarUnaCancion(id);

            if (cancion == null) {
                String msg = URLEncoder.encode(
                        "La canción no existe.", StandardCharsets.UTF_8);

                response.sendRedirect(request.getContextPath()
                        + "/SvCancionListar?error=" + msg);
                return;
            }

            request.setAttribute("cancion", cancion);

            request.getRequestDispatcher(
                    "/WEB-INF/vistas/cancionEditar.jsp").forward(request, response);

        } catch (NumberFormatException e) {
            String msg = URLEncoder.encode(
                    "El ID de la canción no es válido.", StandardCharsets.UTF_8);

            response.sendRedirect(request.getContextPath()
                    + "/SvCancionListar?error=" + msg);
        }
    }

    // POST: recibir los datos y guardar los cambios.
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String titulo = request.getParameter("titulo");
            float duracion = Float.parseFloat(request.getParameter("duracion"));
            int anio = Integer.parseInt(request.getParameter("anio"));

            Cancion cancion = controladora.BuscarUnaCancion(id);

            if (cancion == null) {
                throw new Exception("La canción no existe.");
            }

            cancion.setTitulo(titulo);
            cancion.setDuracion(duracion);
            cancion.setAnio(anio);

            controladora.editarCancion(cancion);

            response.sendRedirect(request.getContextPath() + "/SvCancionListar");

        } catch (NumberFormatException e) {
            String msg = URLEncoder.encode(
                    "El ID, la duración y el año deben ser números.",
                    StandardCharsets.UTF_8);

            response.sendRedirect(request.getContextPath()
                    + "/SvCancionListar?error=" + msg);

        } catch (Exception e) {
            String mensaje = URLEncoder.encode(
                    e.getMessage() == null
                            ? "No se pudo editar la canción."
                            : e.getMessage(),
                    StandardCharsets.UTF_8);

            response.sendRedirect(request.getContextPath()
                    + "/SvCancionListar?error=" + mensaje);
        }
    }
}
