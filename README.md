# Taller AutoPlus

Aplicación de escritorio en JavaFX para gestionar los vehículos de un taller mecánico y sus reparaciones.

**Autor:** Pablo Escotto Pérez

## Requisitos

- JDK 27
- Maven (o el que incluye IntelliJ IDEA)

JavaFX se descarga solo como dependencia de Maven.

## Ejecución

Desde la terminal, en la carpeta del proyecto:

```
mvn clean javafx:run
```

Desde IntelliJ IDEA: abrir el proyecto, esperar a que cargue Maven y ejecutar la clase
`tallermecanico.launcher.Launcher`.

## Uso

- **Ventana principal:** listado de vehículos, búsqueda por matrícula, filtro por tipo y resumen del taller.
  - `Nuevo +` abre el alta de vehículo.
  - La papelera de cada fila elimina el vehículo, previa confirmación.
  - Doble clic en una fila abre su ficha.
- **Alta de vehículo:** matrícula, tipo y propietario son obligatorios.
- **Ficha de vehículo:** datos, historial de reparaciones y totales. `Nuevo +` registra una reparación.

Los datos están en memoria: al cerrar la aplicación se pierden y al abrirla vuelven los de ejemplo.

## Estructura

```
src/main/java/tallermecanico
├── launcher      Arranque de la aplicación y apertura de ventanas
├── controlador   Un controlador por cada vista
├── service       Lógica de negocio y validación
├── dao           Acceso a los datos en memoria
└── model         Vehiculo y Reparacion
src/main/resources
├── vista         Archivos FXML
├── css           Hoja de estilo común
└── img           Logo e iconos
```
