
package com.app.servlets;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Date;

import com.app.logica.Artista;
import com.app.logica.ControladoraLogica;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/SvArtistaCrear")
public class SvArtistaCrear extends HttpServlet {

	private final ControladoraLogica controladora = new ControladoraLogica();

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		try {
			String nombre = request.getParameter("nombre");
			String generoMusical = request.getParameter("generoMusical");
			String nacionalidad = request.getParameter("nacionalidad");
			int edad = Integer.parseInt(request.getParameter("edad"));

			// El JSP no envía fechaNacimiento.
			// Se usa la fecha actual para cumplir la validación de la lógica.
			Artista artista = new Artista(nombre, generoMusical, nacionalidad, edad, new Date());

			controladora.crearArtista(artista);

			response.sendRedirect(request.getContextPath() + "/SvArtistaListar");

		} catch (NumberFormatException e) {
			String msg = URLEncoder.encode("La edad debe ser un número", StandardCharsets.UTF_8);
			
			response.sendRedirect(request.getContextPath() + "/SvArtistaListar?error=" + msg);
		} catch (Exception e) {
			String msg = e.getMessage() == null ? "No se pudo crear el artista." : e.getMessage();

			msg = URLEncoder.encode(msg, StandardCharsets.UTF_8);

			response.sendRedirect(request.getContextPath() + "/SvArtistaListar?error=" + msg);
		}
	}
}
