# Reservas de Alojamiento

Aplicación Android para la gestión y control de reservas de alojamiento. Permite registrar clientes, seleccionar fechas mediante un calendario y administrar la información de las estancias de forma sencilla.

## 📱 Características

- **Calendario Interactivo**: Selección de fecha simplificada mediante un `CalendarView`.
- **Gestión de Reservas**: 
    - Crear nuevas reservas con datos detallados (Nombre, Tipo de alojamiento, Teléfono, Notas).
    - Visualización en lista mediante `RecyclerView`.
    - Eliminación de reservas existentes.
- **Almacenamiento Local**: Uso de base de datos SQLite para persistir la información de manera local en el dispositivo.
- **Interfaz Fluida**: Implementación de `ConstraintLayout` y personalización dinámica por código para asegurar una buena experiencia de usuario y scroll correcto.

## 🛠️ Tecnologías Utilizadas

- **Kotlin**: Lenguaje de programación principal.
- **SQLite**: Motor de base de datos para persistencia de datos local.
- **Android Jetpack**:
    - **AppCompat**: Para soporte de versiones anteriores.
    - **ConstraintLayout**: Diseño de interfaz flexible.
    - **RecyclerView**: Visualización eficiente de listas.
- **Material Components**: Estilizado de componentes de la interfaz.

## 🚀 Instalación y Uso

1. Clona este repositorio.
2. Abre el proyecto en **Android Studio**.
3. Sincroniza el proyecto con los archivos de Gradle.
4. Ejecuta la aplicación en un emulador o dispositivo físico con Android 7.0 (API 24) o superior.

## 📄 Estructura del Proyecto

- `MainActivity.kt`: Lógica principal de la aplicación, manejo de eventos y diálogos.
- `DBHelper.kt`: Gestión de la base de datos SQLite (creación, inserción, consulta y borrado).
- `CitaAdapter.kt`: Adaptador para conectar los datos de las reservas con el `RecyclerView`.
- `Reservas.kt`: Modelo de datos para las reservas.
- `layout/`: Archivos XML que definen la interfaz de usuario.

---
Desarrollado como proyecto de gestión de alojamientos.