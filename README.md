# MedicApp

## Integrantes

- **María Del Mar Murillo Chaves** (Base de datos Room, entidad, DAO, repositorios y convertidores)
- **Yudel Nailea Soto González** (Integración de CRUD en ViewModel y pantallas, búsquedas, diálogos de confirmación, persistencia en UI)

## Descripción

El objetivo consiste en facilitar la organización y el seguimiento de medicamentos, permitir registrar medicamentos, configurar horarios, llevar un historial de tomas y recibir recordatorios.

## Estado del Proyecto - Entregable 1 (Room + CRUD + Pantallas)

### Funcionalidades Completadas
- [x] **Persistencia Local con Room**: Configuración de `AppDatabase`, `MedicationDao`, `MedicationEntity`, `Converters` y `MedicationRoomRepository`.
- [x] **Gestión Completa de Medicamentos (CRUD)**:
  - **Crear / Registrar**: Registro de nuevos medicamentos desde `MedicationActivity`.
  - **Consultar / Buscar**: Búsqueda por ID en `MedicationActivity` y por ID o Nombre en `MedicationListActivity`.
  - **Actualizar / Editar**: Carga de datos existentes en modo edición y actualización persistida.
  - **Eliminar**: Eliminación persistida de medicamentos con diálogos de confirmación desde `MedicationDetailActivity`.
- [x] **Diálogos de Confirmación**: Diálogos de confirmación antes de guardar/actualizar cambios y antes de eliminar un registro.
- [x] **Listado y Filtros**: Visualización dinámica en `MedicationListActivity` con filtros por estado (Todos, Activos, Completados).
- [x] **Persistencia en Inicio**: Visualización de los medicamentos registrados en `MainActivity`.

### Funcionalidades Pendientes
- [ ] Integración en tiempo real con cámara/galería para fotografías de medicamentos.
- [ ] Ubicación geográfica interactiva en tiempo real para farmacias cercanas.
- [ ] Sistema de notificaciones programadas (Push/AlarmManager) para tomas de medicamentos.

## Enlace al Video Demostrativo

- [Video Demostrativo de MedicApp](https://youtube.com/link_de_ejemplo) *(Reemplazar con el enlace final del video)*

---

## Mockups de la Aplicación

### Pantalla de Inicio
Muestra un resumen de los medicamentos registrados, las próximas tomas programadas y los horarios correspondientes.

![Mockup pantalla 1](Mockups/Mockups%201.png)

### Pantalla de Medicamentos
Presenta una lista de los medicamentos registrados con su nombre, fotografía, dosis.

![Mockup pantalla 2](Mockups/Mockups%202.png)

### Pantalla de Registro de Medicamentos
Permite agregar nuevos medicamentos mediante un formulario donde se ingresa el nombre, dosis, presentación, frecuencia, horarios y cantidad disponible.

![Mockup pantalla 3](Mockups/Mockups%203.png)

### Pantalla de Filtros Personalizados
Permite organizar y buscar medicamentos, facilitando la consulta de información específica.

![Mockup pantalla 4](Mockups/Mockups%204.png)

### Pantalla de Farmacias Cercanas
Muestra un mapa interactivo donde el usuario podrá visualizar la ubicación de farmacias y acceder a su ubicación geográfica.

![Mockup pantalla 5](Mockups/Pantalla%204.png)

### Pantalla de Detalle del Medicamento
Muestra la información completa de un medicamento seleccionado y permite modificar sus datos, eliminarlo o registrar una toma.

![Mockup pantalla 6](Mockups/Pantalla%205.png)

### Pantalla de Historial de Tomas
Permite consultar un registro de las tomas de medicamentos, mostrando la fecha, hora y estado de cada una, como tomada, pendiente u omitida.

![Mockup pantalla 7](Mockups/Pantalla%206.png)

### Diálogos de Confirmación
Muestra mensajes importantes y solicita confirmación antes de realizar acciones como eliminar un medicamento.

![Mockup pantalla 8](Mockups/Pantalla%207.png)
