package com.ecommerce.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.*;

@WebServlet({"/generate", "/catalog"})
public class CatalogServlet extends HttpServlet {

    // Lista estática que actuará como "base de datos" en memoria
    private static final List<Map<String, String>> productos = new ArrayList<>();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");
        response.setCharacterEncoding("UTF-8");

        // Recibir datos del formulario
        String nombre = request.getParameter("nombre");
        String categoria = request.getParameter("categoria");
        String precio = request.getParameter("precio");
        String stock = request.getParameter("stock");

        // Crear mapa del producto
        Map<String, String> producto = new HashMap<>();
        producto.put("nombre", nombre);
        producto.put("categoria", categoria);
        producto.put("precio", precio);
        producto.put("stock", stock);
        productos.add(producto); // Guardar producto

        // Redirigir al catálogo
        response.sendRedirect("catalog");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html; charset=UTF-8");
        response.setCharacterEncoding("UTF-8");

        StringBuilder html = new StringBuilder();
        html.append("<html><body style='font-family:Arial;'>");
        html.append("<h2>🛍️ Catálogo de Productos</h2>");
        html.append("<a href='index.html'>➕ Agregar otro producto</a><br><br>");

        if (productos.isEmpty()) {
            html.append("<p>No hay productos registrados aún.</p>");
        } else {
            html.append("<table border='1' cellpadding='6' cellspacing='0'>");
            html.append("<tr><th>Nombre</th><th>Categoría</th><th>Precio</th><th>Stock</th></tr>");
            for (Map<String, String> p : productos) {
                html.append("<tr>")
                    .append("<td>").append(p.get("nombre")).append("</td>")
                    .append("<td>").append(p.get("categoria")).append("</td>")
                    .append("<td>").append(p.get("precio")).append("</td>")
                    .append("<td>").append(p.get("stock")).append("</td>")
                    .append("</tr>");
            }
            html.append("</table>");
        }

        html.append("<br><p>Mostrando tildes y ñ correctamente: á, é, í, ó, ú, ñ.</p>");
        html.append("</body></html>");

        response.getWriter().write(html.toString());
    }
}
