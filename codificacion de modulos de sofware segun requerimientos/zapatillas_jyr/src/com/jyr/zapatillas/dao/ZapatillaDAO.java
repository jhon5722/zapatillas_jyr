package com.jyr.zapatillas.dao;

import com.jyr.zapatillas.modelo.Zapatilla;
import java.util.List;

/**
 * Interfaz Data Access Object (DAO) para la entidad Zapatilla.
 * Define las operaciones CRUD requeridas.
 */
public interface ZapatillaDAO {

    // Operación de Inserción (Create)
    boolean insertar(Zapatilla zapatilla);

    // Operación de Consulta (Read) - Obtener por ID
    Zapatilla obtenerPorId(int id);

    // Operación de Consulta (Read) - Obtener todos
    List<Zapatilla> obtenerTodos();

    // Operación de Actualización (Update)
    boolean actualizar(Zapatilla zapatilla);

    // Operación de Eliminación (Delete)
    boolean eliminar(int id);
}
