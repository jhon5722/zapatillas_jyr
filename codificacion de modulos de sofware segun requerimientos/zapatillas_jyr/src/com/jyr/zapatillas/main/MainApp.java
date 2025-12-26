package com.jyr.zapatillas.main;

import com.jyr.zapatillas.dao.ZapatillaDAOImpl;
import com.jyr.zapatillas.modelo.Zapatilla;
import java.util.List;
import java.util.Scanner;

/**
 * Clase principal que simula la capa de presentación (consola) y la lógica de negocio.
 * Demuestra el uso de las operaciones CRUD implementadas con JDBC.
 */
public class MainApp {

    private static final ZapatillaDAOImpl zapatillaDAO = new ZapatillaDAOImpl();
    private static final Scanner scanner = new Scanner(System.in);

    // Nombramiento de método: camelCase
    public static void main(String[] args) {
        mostrarMenuPrincipal();
    }

    // Nombramiento de método: camelCase
    private static void mostrarMenuPrincipal() {
        int opcion;
        do {
            System.out.println("\n========================================");
            System.out.println("BIENVENIDO A ZAPATILLAS JYR - GESTIÓN");
            System.out.println("========================================");
            System.out.println("1. Gestión de Zapatillas (CRUD)");
            System.out.println("2. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
                switch (opcion) {
                    case 1:
                        menuGestionZapatillas();
                        break;
                    case 2:
                        System.out.println("Saliendo del sistema. ¡Hasta pronto!");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada no válida. Por favor, ingrese un número.");
                opcion = 0;
            }
        } while (opcion != 2);
    }

    // Nombramiento de método: camelCase
    private static void menuGestionZapatillas() {
        int opcion;
        do {
            System.out.println("\n----------------------------------------");
            System.out.println("GESTIÓN DE ZAPATILLAS");
            System.out.println("----------------------------------------");
            System.out.println("1. Insertar Nueva Zapatilla");
            System.out.println("2. Consultar Todas las Zapatillas");
            System.out.println("3. Consultar Zapatilla por ID");
            System.out.println("4. Actualizar Stock/Precio de Zapatilla");
            System.out.println("5. Eliminar Zapatilla");
            System.out.println("6. Volver al Menú Principal");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
                switch (opcion) {
                    case 1:
                        insertarZapatilla();
                        break;
                    case 2:
                        consultarTodasZapatillas();
                        break;
                    case 3:
                        consultarZapatillaPorId();
                        break;
                    case 4:
                        actualizarZapatilla();
                        break;
                    case 5:
                        eliminarZapatilla();
                        break;
                    case 6:
                        System.out.println("Volviendo al menú principal...");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada no válida. Por favor, ingrese un número.");
                opcion = 0;
            }
        } while (opcion != 6);
    }

    // Funcionalidad de Inserción (Create)
    private static void insertarZapatilla() {
        System.out.println("\n--- INSERTAR NUEVA ZAPATILLA ---");
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Marca: ");
        String marca = scanner.nextLine();
        System.out.print("Talla: ");
        double talla = Double.parseDouble(scanner.nextLine());
        System.out.print("Precio: ");
        double precio = Double.parseDouble(scanner.nextLine());
        System.out.print("Stock: ");
        int stock = Integer.parseInt(scanner.nextLine());
        System.out.print("Descripción: ");
        String descripcion = scanner.nextLine();

        Zapatilla nuevaZapatilla = new Zapatilla(nombre, marca, talla, precio, stock, descripcion);

        if (zapatillaDAO.insertar(nuevaZapatilla)) {
            System.out.println("✅ Zapatilla insertada exitosamente (Simulado).");
        } else {
            System.out.println("❌ Error al insertar la zapatilla (Verifique la conexión DB).");
        }
    }

    // Funcionalidad de Consulta (Read All)
    private static void consultarTodasZapatillas() {
        System.out.println("\n--- CONSULTAR TODAS LAS ZAPATILLAS ---");
        List<Zapatilla> zapatillas = zapatillaDAO.obtenerTodos();

        if (zapatillas.isEmpty()) {
            System.out.println("No hay zapatillas registradas.");
        } else {
            System.out.println("ID | Nombre | Marca | Talla | Precio | Stock");
            System.out.println("---|--------|-------|-------|--------|------");
            for (Zapatilla z : zapatillas) {
                System.out.printf("%d | %s | %s | %.1f | %.2f | %d\n",
                        z.getIdZapatilla(), z.getNombre(), z.getMarca(), z.getTalla(), z.getPrecio(), z.getStock());
            }
        }
    }

    // Funcionalidad de Consulta (Read by ID)
    private static void consultarZapatillaPorId() {
        System.out.println("\n--- CONSULTAR ZAPATILLA POR ID ---");
        System.out.print("Ingrese el ID de la zapatilla: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            Zapatilla zapatilla = zapatillaDAO.obtenerPorId(id);

            if (zapatilla != null) {
                System.out.println("✅ Zapatilla encontrada:");
                System.out.println(zapatilla.toString());
            } else {
                System.out.println("❌ Zapatilla con ID " + id + " no encontrada.");
            }
        } catch (NumberFormatException e) {
            System.out.println("ID no válido.");
        }
    }

    // Funcionalidad de Actualización (Update)
    private static void actualizarZapatilla() {
        System.out.println("\n--- ACTUALIZAR ZAPATILLA ---");
        System.out.print("Ingrese el ID de la zapatilla a actualizar: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            Zapatilla zapatillaExistente = zapatillaDAO.obtenerPorId(id);

            if (zapatillaExistente == null) {
                System.out.println("❌ Zapatilla con ID " + id + " no encontrada.");
                return;
            }

            System.out.println("Zapatilla actual: " + zapatillaExistente.toString());
            System.out.println("Ingrese nuevos valores (deje vacío para mantener el actual):");

            System.out.print("Nuevo Nombre (" + zapatillaExistente.getNombre() + "): ");
            String nombre = scanner.nextLine();
            if (!nombre.isEmpty()) zapatillaExistente.setNombre(nombre);

            System.out.print("Nueva Marca (" + zapatillaExistente.getMarca() + "): ");
            String marca = scanner.nextLine();
            if (!marca.isEmpty()) zapatillaExistente.setMarca(marca);

            System.out.print("Nueva Talla (" + zapatillaExistente.getTalla() + "): ");
            String tallaStr = scanner.nextLine();
            if (!tallaStr.isEmpty()) zapatillaExistente.setTalla(Double.parseDouble(tallaStr));

            System.out.print("Nuevo Precio (" + zapatillaExistente.getPrecio() + "): ");
            String precioStr = scanner.nextLine();
            if (!precioStr.isEmpty()) zapatillaExistente.setPrecio(Double.parseDouble(precioStr));

            System.out.print("Nuevo Stock (" + zapatillaExistente.getStock() + "): ");
            String stockStr = scanner.nextLine();
            if (!stockStr.isEmpty()) zapatillaExistente.setStock(Integer.parseInt(stockStr));

            System.out.print("Nueva Descripción (" + zapatillaExistente.getDescripcion() + "): ");
            String descripcion = scanner.nextLine();
            if (!descripcion.isEmpty()) zapatillaExistente.setDescripcion(descripcion);

            if (zapatillaDAO.actualizar(zapatillaExistente)) {
                System.out.println("✅ Zapatilla actualizada exitosamente (Simulado).");
            } else {
                System.out.println("❌ Error al actualizar la zapatilla (Verifique la conexión DB).");
            }

        } catch (NumberFormatException e) {
            System.out.println("Entrada numérica no válida.");
        }
    }

    // Funcionalidad de Eliminación (Delete)
    private static void eliminarZapatilla() {
        System.out.println("\n--- ELIMINAR ZAPATILLA ---");
        System.out.print("Ingrese el ID de la zapatilla a eliminar: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());

            if (zapatillaDAO.eliminar(id)) {
                System.out.println("✅ Zapatilla con ID " + id + " eliminada exitosamente (Simulado).");
            } else {
                System.out.println("❌ Error al eliminar la zapatilla o ID no encontrado (Verifique la conexión DB).");
            }
        } catch (NumberFormatException e) {
            System.out.println("ID no válido.");
        }
    }
}
