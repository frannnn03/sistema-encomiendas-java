# Sistema de Control de Encomiendas (Java)

Aplicación de escritorio para gestionar y hacer seguimiento a las encomiendas de un courier. Proyecto del **Curso Integrador I: Sistemas Software** (UTP, 2024), hecho en equipo de 4 integrantes. Mi rol fue **desarrolladora líder**.

## El problema

Trabajaba en el área de almacén y devoluciones de un courier de Lima, y de ahí salió el caso:

- El estado de cada paquete se actualizaba a mano, con errores y retrasos.
- El cuadre de caja diario no cuadraba.
- No había permisos por rol: cualquiera podía entrar a cualquier pantalla.

## Qué hace

- Login con acceso por roles: el administrador y el coordinador ven ventanas distintas.
- Registro de paquetes, pesaje y categorías.
- Gestión de envíos y asignación de motorizados.
- Registro de pagos.
- Seguimiento del estado de cada envío.

## Cómo está hecho

- **Java (Swing)** con NetBeans.
- **MySQL** como base de datos (conector JDBC).
- Arquitectura **MVC** con capa **DAO** (una clase por entidad: `EncomiendaDAO`, `RepartidorDAO`, `PagoDAO`, etc.) y objetos **DTO**.

```
src/
├── BasedeDatos/       conexión a MySQL
├── ClasesModeloDAO/   acceso a datos
├── ClasesModeloDTO/   entidades
├── MisInterfaces/     interfaces de los DAO
├── Vista/             login y ventanas por rol
└── pnlInterfaces/     paneles de registro y gestión
```

## Cómo ejecutarlo

1. Importa `base-de-datos/prueba1.sql` en MySQL (crea la base `prueba1`).
2. Abre la carpeta en NetBeans. Las librerías están en `lib/`.
3. Si tu MySQL tiene clave, cámbiala en `src/BasedeDatos/Conexion.java`.
4. Ejecuta el proyecto.

Los datos de la base son de prueba.

## Versión web

En 2026 llevé este sistema a la web y lo amplié: [sistema-encomiendas-web](https://flourishing-platypus-c71899.netlify.app).
