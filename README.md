# BasicApp-Android

App Android creada para **aprender desarrollo con Kotlin y Jetpack Compose**. Reúne en un menú principal ("Eithax App") varias mini-aplicaciones, cada una pensada para practicar conceptos distintos.

## Funcionalidades

### Calculadora de IMC
- Selección de género, altura (de 120 a 220 cm), peso y edad.
- Pantalla de resultado con el IMC, su categoría y un color según el rango.
- El cálculo usa solo la altura y el peso; el género y la edad no influyen en el resultado.

| IMC | Categoría |
|---|---|
| Menos de 18,5 | Bajo peso |
| De 18,5 a menos de 25 | Normal |
| De 25 a menos de 30 | Sobrepeso |
| 30 o más | Obesidad |

### Ajustes
- Nombre de usuario e interruptores de notificaciones, sonidos y vibración.
- Las preferencias se guardan con DataStore y se conservan al cerrar la app.
- Botón para restablecer los valores por defecto.
- Por ahora las preferencias solo se guardan: no activan notificaciones, sonidos ni vibración.

### Pokédex
- Listado de Pokémon con scroll infinito, en páginas de 20.
- Buscador por nombre (filtra solo los Pokémon ya cargados).
- Detalle con datos de Pokédex, entrenamiento y crianza.
- Selector de sprites: normal, de espaldas y *shiny*.
- Requiere conexión a internet. Los datos provienen de [PokéAPI](https://pokeapi.co/).

## Qué se practica

- Composables básicos: `Text`, `Button`, `Image`, `TextField`, `Box`, `Row`, `Column` y `LazyColumn`.
- Estado con `remember` y `rememberSaveable`, y *state hoisting*.
- Componentes reutilizables y `Scaffold` con `TopAppBar`.
- Navegación entre pantallas con Navigation 3.
- Persistencia local con DataStore Preferences.
- Corrutinas, `Flow` y consumo de una API REST.

## Tecnologías

- Kotlin
- Jetpack Compose y Material 3
- Navigation 3
- DataStore Preferences
- Retrofit con kotlinx.serialization
- Coil 3 para la carga de imágenes
- Gradle (Kotlin DSL) con catálogo de versiones

## Estructura del proyecto

```
app/src/main/java/com/example/cursobasicoandroid/
├── MainActivity.kt      # Punto de entrada
├── core/                # Rutas y navegación
├── features/
│   ├── MenuScreen.kt    # Menú principal
│   ├── imc/             # Calculadora de IMC
│   ├── pokemon/         # Pokédex
│   └── settings/        # Ajustes
├── composables/         # Ejemplos de componentes de Compose
├── exercises/           # Ejercicios de maquetación
└── ui/theme/            # Colores, tipografía y tema
```

Los archivos de `composables/` y `exercises/` son prácticas sueltas que no aparecen en el menú. Muchos tienen `@Preview` para verlos desde Android Studio.

## Cómo ejecutarlo

### Requisitos
- Una versión reciente de Android Studio, compatible con Android Gradle Plugin 9.4.1.
- Android SDK 37.
- Un emulador o dispositivo con Android 8.0 (API 26) o superior.

### Pasos
1. Clona el repositorio:
   ```bash
   git clone https://github.com/Eithax/BasicApp-Android.git
   ```
2. Abre la carpeta `BasicApp-Android` en Android Studio.
3. Espera a que termine la sincronización de Gradle.
4. Selecciona un dispositivo y pulsa **Run**.

No hace falta ninguna clave de API.

## Autor

Hecho por [Eithax](https://github.com/Eithax).

## Aviso

Proyecto con fines educativos. Pokémon y sus nombres e imágenes son propiedad de sus respectivos titulares; este proyecto no está afiliado a ellos.
