package com.ecommerce.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/generate-old")

public class GenerateServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        // Fuerza codificación UTF-8
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");
        response.setCharacterEncoding("UTF-8");

        // Recibe datos del formulario
        String nombre = request.getParameter("nombre");
        String categoria = request.getParameter("categoria");
        String precio = request.getParameter("precio");
        String stock = request.getParameter("stock");

        // Devuelve resultado dinámico
        response.getWriter().write(
            "<html><body style='font-family:Arial;'>" +
            "<h2>✅ Clase generada correctamente</h2>" +
            "<pre>" +
            "public class Producto {\n" +
            "    private String nombre = \"" + nombre + "\";\n" +
            "    private String categoria = \"" + categoria + "\";\n" +
            "    private double precio = " + precio + ";\n" +
            "    private int stock = " + stock + ";\n" +
            "}\n" +
            "</pre>" +
            "<p>Prueba de tildes y ñ: á, é, í, ó, ú, ñ.</p>" +
            "</body></html>"
        );
    }
}
