# AutoPlus

Aplicación de escritorio desarrollada con Java y JavaFX para gestionar los vehículos y las reparaciones de un taller.

## Funciones

- Consultar todos los vehículos y buscar por matrícula o filtrar por tipo.
- Dar de alta vehículos con sus datos de matriculación y propietario.
- Abrir la ficha desde el listado para consultar los datos y el historial de reparaciones.
- Registrar reparaciones y consultar cuántas tiene cada vehículo y su coste acumulado.
- Consultar en la ventana principal el número de vehículos por tipo y la facturación total.

Los datos de ejemplo están definidos en `data.Data`. Tanto esos datos como los cambios realizados durante el uso se guardan solo en memoria y se pierden al cerrar la aplicación. El proyecto no utiliza bases de datos.

## Organización

- `controller`: controladores de las ventanas principal, alta y ficha.
- `model`: modelos `Vehiculo` y `Reparacion`.
- `data`: datos de ejemplo y lista compartida en memoria.
- `src/main/resources`: vistas FXML, estilos y logotipo.

## Ejecución

Se necesita Java 27. El proyecto incluye Maven Wrapper, así que no hace falta instalar Maven por separado. Desde la carpeta del proyecto, ejecuta:

```powershell
.\mvnw.cmd javafx:run
```

La aplicación se inicia en la ventana principal. Desde allí se puede abrir el alta o seleccionar un vehículo para consultar su ficha.

## Autoría

Francis Romero Flores
