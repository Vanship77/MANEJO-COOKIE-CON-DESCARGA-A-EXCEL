package services;
// 📦 Indica que esta clase pertenece al paquete 'services'.
// Esto mantiene una estructura ordenada por capas (por ejemplo: models, services, controllers, etc.).

/**
 * AUTOR : GABRIEL QUIJIJE PAZMIÑO
 * FECHA : 06/11/25
 *
 * DESCRIPCIÓN : Esta clase implementa la interfaz ProductoService.
 * Proporciona una lista de productos de ejemplo, simulando lo que
 * en un caso real sería una consulta a base de datos.
 *
 *
 */

import models.Producto;       //  Importa la clase Producto del paquete 'models'
import java.util.Arrays;      //  Importa la clase Arrays para crear listas rápidas
import java.util.List;        //  Importa la clase List para manejar listas de productos

/**
 * La clase ProductoServiceImplement implementa la interfaz ProductoService.
 * Esto significa que está obligada a definir el método 'listar()'
 * que fue declarado en la interfaz.
 */
public class ProductoServiceImplement implements ProductoService {

    /**
     * Implementación del método listar().
     * Este método devuelve una lista de objetos Producto.
     * En este ejemplo, los productos son creados de forma estática (en memoria).
     *
     * @return una lista de productos predefinidos
     */
    @Override
    public List<Producto> listar() {
        // Arrays.asList() crea una lista inmutable con los objetos proporcionados.
        return Arrays.asList(
                new Producto(1L, "Laptop", "Computación", 250.25),
                new Producto(2L, "Refrigeradora", "Cocina", 745.31),
                new Producto(3L, "Cama", "Dormitorio", 350.21)
        );
    }
}
