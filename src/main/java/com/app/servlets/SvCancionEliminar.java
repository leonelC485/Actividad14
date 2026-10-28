
package com.app.servlets;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import com.app.logica.ControladoraLogica;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/SvCancionEliminar")
public class SvCancionEliminar extends HttpServlet {

    private final ControladoraLogica controladora = new ControladoraLogica();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            controladora.eliminarCancion(id);

            response.sendRedirect(
                    request.getContextPath() + "/SvCancionListar");

        } catch (NumberFormatException e) {
            String mensaje = URLEncoder.encode(
                    "El ID de la canción no es válido.",
                    StandardCharsets.UTF_8);

            response.sendRedirect(
                    request.getContextPath() + "/SvCancionListar?error=" + mensaje);

        } catch (Exception e) {
            String mensaje = URLEncoder.encode(
                    e.getMessage() == null
                            ? "No se pudo eliminar la canción."
                            : e.getMessage(),
                    StandardCharsets.UTF_8);

            response.sendRedirect(
                    request.getContextPath() + "/SvCancionListar?error=" + mensaje);
        }
    }
}
