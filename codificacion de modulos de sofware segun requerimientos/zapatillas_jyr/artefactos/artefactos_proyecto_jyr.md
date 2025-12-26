# Artefactos del Ciclo del Software - Proyecto "Zapatillas JYR"

**Proyecto:** Zapatillas JYR - Plataforma de Venta de Zapatillas Online
**Tecnologías de Implementación (Módulo de Datos):** Java, JDBC, MySQL

---

## 1. Historias de Usuario (User Stories)

Las siguientes historias de usuario definen las funcionalidades clave del sistema desde la perspectiva de los actores principales: el **Cliente** y el **Administrador**.

| ID | Actor | Funcionalidad | Criterios de Aceptación |
| :--- | :--- | :--- | :--- |
| HU001 | Cliente | **Ver Catálogo de Zapatillas** | El usuario puede ver una lista de todas las zapatillas disponibles con su nombre, marca y precio. |
| HU002 | Cliente | **Filtrar y Buscar Zapatillas** | El usuario puede buscar zapatillas por nombre y aplicar filtros por marca, talla y rango de precio. |
| HU003 | Cliente | **Ver Detalle de Zapatilla** | Al seleccionar una zapatilla, el usuario puede ver su descripción completa, tallas disponibles y stock. |
| HU004 | Cliente | **Añadir al Carrito** | El usuario puede seleccionar una talla y añadir la cantidad deseada de una zapatilla al carrito de compras. |
| HU005 | Cliente | **Realizar Pedido** | El usuario puede confirmar los artículos en su carrito, proporcionar la información de envío y finalizar la compra. |
| HU006 | Administrador | **Añadir Nueva Zapatilla** | El administrador puede ingresar todos los datos de una nueva zapatilla (nombre, marca, precio, stock, descripción) al catálogo. |
| HU007 | Administrador | **Actualizar Zapatilla** | El administrador puede modificar el precio, el stock o la descripción de cualquier zapatilla existente. |
| HU008 | Administrador | **Eliminar Zapatilla** | El administrador puede retirar una zapatilla del catálogo. |
| HU009 | Administrador | **Consultar Pedidos** | El administrador puede ver una lista de todos los pedidos realizados y su estado actual. |

---

## 2. Diagrama de Clases (Estructura Lógica)

El diagrama de clases representa la estructura de las entidades principales del sistema y sus relaciones.

### Clases Principales

| Clase | Atributos | Métodos Clave |
| :--- | :--- | :--- |
| **Zapatilla** | `idZapatilla` (int), `nombre` (String), `marca` (String), `talla` (double), `precio` (double), `stock` (int), `descripcion` (String) | `getters()`, `setters()`, `toString()` |
| **Usuario** | `idUsuario` (int), `nombre` (String), `email` (String), `password` (String), `rol` (String) | `getters()`, `setters()`, `toString()` |
| **Pedido** | `idPedido` (int), `idUsuario` (int), `fechaPedido` (Date), `total` (double), `estado` (String) | `getters()`, `setters()`, `calcularTotal()` |
| **DetallePedido** | `idDetalle` (int), `idPedido` (int), `idZapatilla` (int), `cantidad` (int), `precioUnitario` (double) | `getters()`, `setters()` |

### Relaciones

*   **Usuario** (1) -- (N) **Pedido**: Un usuario puede tener muchos pedidos.
*   **Pedido** (1) -- (N) **DetallePedido**: Un pedido se compone de muchos detalles.
*   **Zapatilla** (1) -- (N) **DetallePedido**: Una zapatilla puede estar en muchos detalles de pedido.

---

## 3. Diagrama de Casos de Uso (Funcionalidad)

El diagrama de casos de uso muestra las interacciones entre los actores y el sistema.

### Actores

*   **Cliente:** Usuario que compra zapatillas.
*   **Administrador:** Usuario que gestiona el catálogo y los pedidos.

### Casos de Uso

| Caso de Uso | Descripción | Actor Principal |
| :--- | :--- | :--- |
| **Consultar Catálogo** | Permite al cliente ver y buscar zapatillas. | Cliente |
| **Gestionar Carrito** | Permite al cliente añadir, modificar o eliminar ítems antes de la compra. | Cliente |
| **Realizar Compra** | Proceso de pago y confirmación del pedido. | Cliente |
| **CRUD Zapatillas** | Permite al administrador Crear, Leer, Actualizar y Eliminar zapatillas. | Administrador |
| **Gestionar Pedidos** | Permite al administrador consultar y actualizar el estado de los pedidos. | Administrador |

---

## 4. Prototipo de Interfaz (Demostración de Consola)

Dado que el enfoque es la codificación del módulo de datos (JDBC), el prototipo de interfaz se centrará en una aplicación de consola simple para demostrar las funcionalidades CRUD.

### Menú Principal (Consola)

\`\`\`
========================================
BIENVENIDO A ZAPATILLAS JYR - GESTIÓN
========================================
1. Gestión de Zapatillas (CRUD)
2. Gestión de Usuarios (CRUD)
3. Salir
----------------------------------------
Seleccione una opción:
\`\`\`

### Submenú de Gestión de Zapatillas

\`\`\`
----------------------------------------
GESTIÓN DE ZAPATILLAS
----------------------------------------
1. Insertar Nueva Zapatilla
2. Consultar Todas las Zapatillas
3. Consultar Zapatilla por ID
4. Actualizar Stock/Precio de Zapatilla
5. Eliminar Zapatilla
6. Volver al Menú Principal
----------------------------------------
Seleccione una opción:
\`\`\`

Este prototipo asegura que el módulo de datos (JDBC) pueda ser probado exhaustivamente para cada una de las operaciones requeridas (inserción, consulta, actualización y eliminación).
