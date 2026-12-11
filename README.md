# CafeRuta - Proyecto PMDM

Aplicación Android de guía de cafeterías desarrollada en Kotlin.

## Historial de Versiones

### Versión 1.0 - Planificación y Login
- Pantalla de inicio de sesión (`LoginActivity`) con validación de credenciales (`iniciarLogin()` y `estaLogeado()`), avisos mediante `Toast` y paso de datos por `Intent` hacia la actividad principal.

### Versión 1.1 - Listados con RecyclerView y Fragmentos
- Pantalla principal (`MainActivity`) dividida en dos fragmentos mediante `FragmentContainerView`:
  - **Fragmento superior (`CategoriasFragment`):** listado horizontal (< 20% de altura) con las categorías (`Todas`, `Especialidad`, `Brunch`, `Pastelería`, `Terraza`) para filtrar el catálogo.
  - **Fragmento inferior (`CafeteriasFragment`):** listado vertical con tarjetas `CardView` e imágenes cargadas con Glide.
- Clases POJO (`Cafeteria`, `Categoria`), repositorio en memoria (`Repository`) y listeners mediante funciones lambda para eliminar elementos.

### Versión 1.2 - CRUD completo con DialogFragment
- **Alta (`DialogNewCafeteria`):** botón flotante `+` que abre un diálogo personalizado para dar de alta nuevas cafeterías validando que no haya campos vacíos.
- **Edición (`DialogEditCafeteria`):** reutilización del diseño `dialog_cafeteria.xml` cargando los datos actuales mediante `Bundle` y actualizando la tarjeta en el listado.
- **Borrado (`DialogDeleteCafeteria`):** diálogo de confirmación antes de eliminar un elemento del `RecyclerView`.