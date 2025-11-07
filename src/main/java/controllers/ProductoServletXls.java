package controllers;

/**
 *
 * AUTOR: GABRIEL QUIJIJE PAZMIÑO
 * FECHA: 06/11/2025
 * DESCRIPCIÓN:
 * La clase ProductoServletXls actúa como un controlador dentro de la aplicación web.
 * Su función principal es gestionar las solicitudes HTTP relacionadas con los productos,
 * permitiendo mostrar la información en diferentes formatos de salida:
 *
 * - HTML: Muestra la lista de productos en una tabla dentro de una página web.
 * - XLS: Exporta los productos en formato Excel descargable.
 * - JSON: Devuelve los productos en formato JSON, útil para integraciones o APIs.
 *
 * Este servlet demuestra el uso de la anotación @WebServlet con múltiples rutas,
 * el manejo de cabeceras HTTP y la generación dinámica de contenido en distintos formatos.
 */

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Producto;
import services.ProductoService;
import services.ProductoServiceImplement;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

// Se configura el servlet para responder a tres rutas distintas
@WebServlet({"/productos.html", "/productos.xls", "/productojson"})
public class ProductoServletXls extends HttpServlet {

    // Método principal que atiende las solicitudes GET (cuando el usuario entra a una URL)
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Se instancia el servicio que se encarga de obtener los productos (desde la base de datos o lista simulada)
        ProductoService service = new ProductoServiceImplement();
        List<Producto> productos = service.listar();

        // Se obtiene la ruta usada por el cliente para determinar el formato de salida
        String servletPath = req.getServletPath();

        // Variables booleanas que indican qué tipo de salida se debe generar
        boolean esXls = servletPath.endsWith(".xls");    // Para exportar a Excel
        boolean esJson = servletPath.endsWith("json");   // Para mostrar como JSON

        // ==========================================================
        //       BLOQUE 1: EXPORTACIÓN EN FORMATO EXCEL
        // ==========================================================
        if (esXls) {
            // Se indica al navegador que el contenido será un archivo Excel
            resp.setContentType("application/vnd.ms-excel");
            // Cabecera para forzar la descarga con un nombre específico
            resp.setHeader("Content-Disposition", "attachment; filename=productos.xls");

            try (PrintWriter out = resp.getWriter()) {
                // Encabezados de las columnas
                out.println("ID\tNombre\tCategoria\tPrecio");

                // Se recorre la lista de productos y se imprimen separados por tabulaciones
                for (Producto p : productos) {
                    out.println(p.getIdProducto() + "\t" + p.getNombre() + "\t" + p.getCategoria() + "\t" + p.getPrecio());
                }
            }
            return; // Finaliza aquí si se generó el archivo Excel
        }

        // ==========================================================
        //       BLOQUE 2: RESPUESTA EN FORMATO JSON
        // ==========================================================
        if (esJson) {
            // Se especifica el tipo de contenido JSON
            resp.setContentType("application/json;charset=UTF-8");

            try (PrintWriter out = resp.getWriter()) {
                // Se construye manualmente el JSON
                out.println("[");
                for (int i = 0; i < productos.size(); i++) {
                    Producto p = productos.get(i);
                    out.println("  {");
                    out.println("    \"id\": " + p.getIdProducto() + ",");
                    out.println("    \"nombre\": \"" + p.getNombre() + "\",");
                    out.println("    \"categoria\": \"" + p.getCategoria() + "\",");
                    out.println("    \"precio\": " + p.getPrecio());
                    out.print("  }");

                    // Si no es el último producto, se agrega una coma
                    if (i < productos.size() - 1) out.println(",");
                }
                out.println("\n]");
            }
            return; // Finaliza aquí si se generó la salida JSON
        }

        // ==========================================================
        //       BLOQUE 3: SALIDA POR DEFECTO EN FORMATO HTML
        // ==========================================================
        resp.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = resp.getWriter()) {
            // Se genera la estructura básica de una página HTML
            out.print("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='utf-8'>");
            out.println("<title>Listado de Productos</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Listado de Productos</h1>");

            // Enlaces para descargar en Excel o ver en formato JSON
            out.println("<p><a href='" + req.getContextPath() + "/productos.xls'>Exportar a Excel</a></p>");
            out.println("<p><a href='" + req.getContextPath() + "/productojson'>Mostrar JSON</a></p>");

            // Tabla HTML que muestra los productos
            out.println("<table border='1' cellpadding='5'>");
            out.println("<tr>");
            out.println("<th>ID</th>");
            out.println("<th>Nombre</th>");
            out.println("<th>Categoria</th>");
            out.println("<th>Precio</th>");
            out.println("</tr>");

            // Se recorre la lista y se agregan filas a la tabla
            productos.forEach(p -> {
                out.println("<tr>");
                out.println("<td>" + p.getIdProducto() + "</td>");
                out.println("<td>" + p.getNombre() + "</td>");
                out.println("<td>" + p.getCategoria() + "</td>");
                out.println("<td>" + p.getPrecio() + "</td>");
                out.println("</tr>");
            });

            // Cierre de la tabla y el documento HTML
            out.println("</table>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}
