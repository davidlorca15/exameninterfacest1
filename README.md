# Taller AutoPlus

Aplicación de escritorio en JavaFX para la gestión de vehículos y su historial de reparaciones en un taller.

## Funcionalidades

- Listado de vehículos registrados con búsqueda por matrícula y filtro por tipo (`TURISMO`, `GT`, `MOTO`, `MONOPLAZA`, `RALLY`).
- Alta de nuevos vehículos.
- Ficha del vehículo con su historial de reparaciones y registro de nuevas reparaciones.
- Resumen del taller con conteo por tipo de vehículo y total facturado.

## Estructura principal

- `src/main/java/com/cesur/tallerautoplus/Main.java`: punto de entrada y navegación entre vistas.
- `src/main/java/com/cesur/tallerautoplus/controller/`: controladores de las vistas (`MainController`, `AltaVehiculoController`, `FichaVehiculoController`).
- `src/main/java/com/cesur/tallerautoplus/model/` y `data/`: modelo de datos (`Taller`, `Vehiculo`, `TipoVehiculo`) y datos iniciales.
- `src/main/resources/com/cesur/taller_autoplus/`: archivos FXML (`main-view.fxml`, `alta-vehiculo-view.fxml`, `ficha-vehiculo-view.fxml`) y hoja de estilos (`styles.css`).

## Ejecución

Desde la raíz del proyecto con Maven:

```bash
mvn clean javafx:run
