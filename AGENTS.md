# Instrucciones para agentes de IA

## Objetivo
Aplicación de escritorio para el Taller AutoPlus: gestión de vehículos y reparaciones (historias H1 a H8).

## Stack
Java 27, JavaFX 27 (controls y fxml) y Maven. Sin base de datos ni ficheros: datos en memoria.

## Estructura
Flujo de llamadas: `controlador` → `service` → `dao` → `model`. Vistas FXML, CSS e imágenes en `src/main/resources`.

## Convenciones
- Código, comentarios y mensajes en español.
- La interfaz se define en FXML; los controladores solo gestionan eventos y actualizan la vista.
- La validación va en `TallerService`, que lanza `IllegalArgumentException` con el mensaje para el usuario.
- Los controles se inicializan en `initialize()`, nunca en el constructor.
- Los estilos van en `estilo.css`, no en línea.

## Manual de estilo
- Azul `#1F3A5F` (cabeceras y botones principales) y amarillo `#F5B700` (acciones destacadas y selección), más blanco y grises.
- Títulos a 22 pt en negrita, subtítulos a 16 pt y texto a 14 pt.
- Toda ventana incluye `cabecera.fxml` (logo y nombre del alumno).

## Comandos
- Compilar: `mvn clean compile`
- Ejecutar: `mvn clean javafx:run`

## Flujo de trabajo
- Una historia de usuario cada vez.
- La IA **no ejecuta commits**: los hace siempre el alumno.
