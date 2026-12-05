# Recetario

Prototipo de app Android para guardar y consultar recetas de cocina, con diseño en Material Design y modo claro y oscuro.

Proyecto desarrollado en la carrera de Ingeniería en Informática (INACAP).

<!-- Agrega aquí capturas de las pantallas:
<img src="docs/login.png" width="200"> <img src="docs/lista.png" width="200"> <img src="docs/detalle.png" width="200"> -->

## Pantallas

| Pantalla | Qué contiene |
| --- | --- |
| Inicio de sesión | Correo, contraseña, «Recordarme» y enlace a registro |
| Registro | Nombre de usuario, correo, contraseña, nivel en la cocina y aceptación de términos |
| Mis recetas | Lista de recetas con accesos a agregar receta y sugerencias con IA |
| Detalle | Categoría, tiempo, dificultad, ingredientes, preparación y marcar como favorita |
| Agregar receta | Formulario con categoría, dificultad, tiempo, porciones, ingredientes y preparación |
| Sugerir con IA | Formulario para pedir una receta a partir de ingredientes y tipo de comida |

## Estado

Esta versión contiene el diseño de las 6 pantallas (layouts XML y actividades). Próximos pasos:

- [ ] Navegación entre pantallas
- [ ] Guardar recetas en una base de datos local (Room)
- [ ] Conectar la pantalla de sugerencias a una API de IA

## Tecnologías

Kotlin · Android SDK (minSdk 26, targetSdk 36) · Material Components · ConstraintLayout · Gradle (Kotlin DSL)

## Cómo ejecutarlo

1. Clona el repositorio: `git clone https://github.com/connymontero/Recetario.git`
2. Ábrelo en Android Studio y espera a que Gradle sincronice.
3. Ejecuta la app en un emulador o en un teléfono con Android 8.0 o superior.

## Autora

Constanza Montero · [GitHub](https://github.com/connymontero) · [LinkedIn](https://www.linkedin.com/in/constanza-alejandra-montero-flores-5157942ba)
