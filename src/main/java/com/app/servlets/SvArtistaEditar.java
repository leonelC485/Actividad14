
package com.app.servlets;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.app.logica.Artista;
import com.app.logica.ControladoraLogica;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/SvArtistaEditar")
public class SvArtistaEditar extends HttpServlet {

    private final ControladoraLogica controladora = new ControladoraLogica();

    // GET: buscar al artista y mostrar el formulario.
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            Artista artista = controladora.buscarUnArtista(id);

            if (artista == null) {
                String msg = URLEncoder.encode(
                        "El artista no existe.", StandardCharsets.UTF_8);

                response.sendRedirect(request.getContextPath()
                        + "/SvArtistaListar?error=" + msg);
                return;
            }

            request.setAttribute("artista", artista);

            request.getRequestDispatcher(
                    "/WEB-INF/vistas/editarArtista.jsp").forward(request, response);

        } catch (NumberFormatException e) {
            String msg = URLEncoder.encode(
                    "El ID del artista no es válido.", StandardCharsets.UTF_8);

            response.sendRedirect(request.getContextPath()
                    + "/SvArtistaListar?error=" + msg);
        }
    }

    // POST: recibir los datos y guardar los cambios.
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String nombre = request.getParameter("nombre");
            String generoMusical = request.getParameter("generoMusical");
            String nacionalidad = request.getParameter("nacionalidad");
            int edad = Integer.parseInt(request.getParameter("edad"));


            // Buscamos al artista que ya existe.
            Artista artista = controladora.buscarUnArtista(id);

            if (artista == null) {
                throw new Exception("El artista no existe.");
            }

            // Modificamos sus datos.
            artista.setNombre(nombre);
            artista.setGeneroMusical(generoMusical);
            artista.setNacionalidad(nacionalidad);
            artista.setEdad(edad);

            // Validar y guardar los cambios.
            controladora.editarArtista(artista);

            response.sendRedirect(request.getContextPath() + "/SvArtistaListar");

        } catch (NumberFormatException e) {
            String msg = URLEncoder.encode(
                    "El ID y la edad deben ser números.", StandardCharsets.UTF_8);

            response.sendRedirect(request.getContextPath()
                    + "/SvArtistaListar?error=" + msg);

        } catch (ParseException e) {
            String msg = URLEncoder.encode(
                    "La fecha de nacimiento no es válida.", StandardCharsets.UTF_8);

            response.sendRedirect(request.getContextPath()
                    + "/SvArtistaListar?error=" + msg);

        } catch (Exception e) {
            String mensaje = URLEncoder.encode(
                    e.getMessage() == null
                            ? "No se pudo editar el artista."
                            : e.getMessage(),
                    StandardCharsets.UTF_8);

            response.sendRedirect(request.getContextPath()
                    + "/SvArtistaListar?error=" + mensaje);
        }
    }
}
