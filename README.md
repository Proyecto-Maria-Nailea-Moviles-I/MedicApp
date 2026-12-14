# MedicApp

## Integrantes

- **María Del Mar Murillo Chaves** (Base de datos Room, entidad, DAO, repositorios y convertidores)
- **Yudel Nailea Soto González** (Integración de CRUD en ViewModel y pantallas, búsquedas, diálogos de confirmación, persistencia en UI)

## Descripción

El objetivo consiste en facilitar la organización y el seguimiento de medicamentos, permitir registrar medicamentos, configurar horarios, llevar un historial de tomas y recibir recordatorios.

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

## Tarea 6

Para esta entrega nos enfocamos principalmente en implementar las operaciones CRUD y conectar nuestra aplicación con una base de datos local utilizando Room.

### Distribución de Trabajo por Integrante

#### María Del Mar Murillo Chaves
- Implementación de la base de datos local mediante Room.
- Creación de entidades, DAO y convertidores.
- Implementación del repositorio de medicamentos.
- Persistencia local de medicamentos e historial de tomas.

#### Yudel Nailea Soto González
- Integración de Room con el ViewModel y las pantallas de la aplicación.
- Implementación de las operaciones CRUD: crear, consultar, actualizar y eliminar medicamentos.
- Búsqueda de medicamentos por ID y nombre.
- Búsqueda de medicamentos para activar el modo de edición.
- Diálogo de confirmación antes de actualizar un medicamento.
- Diálogo de confirmación antes de eliminar un medicamento.
- Integración de los datos persistidos con la interfaz de usuario.

### Funcionalidades completadas

- **Registro de medicamentos:** ya podemos agregar medicamentos ingresando su nombre, dosis, presentación, frecuencia, horarios, cantidad disponible, fecha de finalización y notas.

- **Visualización de medicamentos:** los medicamentos registrados se muestran en una lista y podemos seleccionar cualquiera para consultar su información completa.

- **Búsqueda de medicamentos:** implementamos la búsqueda de medicamentos, tanto para encontrarlos en la lista como para cargar su información cuando necesitamos editarlos.

- **Actualización de medicamentos:** ya podemos modificar la información de un medicamento registrado. Antes de guardar los cambios, la aplicación muestra un diálogo de confirmación.

- **Eliminación de medicamentos:** agregamos la opción de eliminar medicamentos con un mensaje de confirmación para evitar eliminaciones accidentales.

- **Base de datos con Room:** implementamos una base de datos local para guardar los medicamentos y sus datos. Ahora la información se mantiene almacenada aunque cerremos la aplicación y volvamos a abrirla.

- **Registro de tomas:** agregamos la opción de marcar un medicamento como tomado. Al hacerlo, se guarda un registro con la fecha y la hora, y también se descuenta una unidad de la cantidad disponible.

- **Historial de tomas:** ya podemos consultar los medicamentos que hemos marcado como tomados. También agregamos un calendario para consultar los registros de una fecha específica.

- **Finalización de tratamientos:** implementamos un botón para marcar un medicamento como finalizado. Antes de realizar el cambio se solicita una confirmación y el estado se guarda en Room.

- **Filtros básicos de medicamentos:** actualmente podemos visualizar todos los medicamentos, solamente los activos o los finalizados.

Con estos cambios logramos que las principales funcionalidades de MedicApp trabajen con datos almacenados localmente, en lugar de depender únicamente de información temporal.

### Funcionalidades pendientes

- **Búsqueda de farmacias cercanas:** tenemos creada la pantalla de farmacias, pero todavía nos falta implementar la búsqueda en el mapa para que el usuario pueda encontrar farmacias reales según su ubicación. También quedan pendientes las opciones para ver detalles y obtener indicaciones de cómo llegar.

- **Mostrar la próxima toma del medicamento:** aunque podemos registrar los horarios de cada medicamento, todavía falta implementar la lógica para que la aplicación calcule cuál es la siguiente toma según la hora y la frecuencia indicada. Queremos que esta información aparezca automáticamente en el inicio y en los detalles del medicamento.

- **Recordatorios y notificaciones:** todavía falta que la aplicación envíe una notificación cuando llegue la hora de tomar un medicamento. Esta función nos parece importante porque uno de los objetivos principales de MedicApp es ayudar a que las personas no olviden sus tratamientos.

- **Mejorar el resumen de la pantalla de inicio:** actualmente podemos ver los medicamentos registrados, pero queremos que también muestre las próximas tomas programadas y otra información útil para el usuario.

### Link del video 
https://drive.google.com/file/d/11UTzquirEqn48yW5DJIAzetYmmHayZbs/view?usp=sharing
