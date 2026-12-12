# 🖥️ PC de Alguien (Someone's PC)

> *"¿Acceder al PC de ALGUIEN?" ... "Sistema de Almacenamiento Pokémon activado."*

Bienvenido a **PC de Alguien**. Este proyecto es una práctica de desarrollo Android (PMDM) diseñada para aprender a consumir APIs REST y gestionar listas de datos e imágenes de forma eficiente.

El nombre rinde homenaje a los juegos originales de **Pokémon Rojo y Azul**. Antes de conocer a **Bill** (el programador del sistema) en su casa de la Ruta 25, el ordenador de los Centros Pokémon se llamaba misteriosamente "PC de Alguien". Al igual que Bill tuvo que programar el sistema, ¡ahora te toca a ti!

## 🎯 Objetivo de la Práctica

El objetivo principal es familiarizarse con la librería **Retrofit** para llamadas de red y **Coil** para la carga de imágenes, integrándolo todo en una interfaz moderna con **Jetpack Compose**.

La app permite:
1.  Consultar la **PokeApi** para obtener la lista de **Generaciones** de Pokémon (Kanto, Johto, Hoenn...) y elegir una en el selector.
2.  Consultar la **PokeApi** para obtener la lista de especies de la generación elegida.
3.  Mostrar los resultados en una rejilla (`LazyVerticalGrid`) con su imagen y nombre.

## 🛠️ Tech Stack & Librerías

El proyecto está construido utilizando las últimas prácticas recomendadas para el desarrollo educativo en Android:

* **Lenguaje:** [Kotlin 2.5.0](https://kotlinlang.org/)
* **Build:** [Android Gradle Plugin 9.5.3](https://developer.android.com/build) (`minSdk` 26, `compileSdk`/`targetSdk` 37)
* **UI:** [Jetpack Compose](https://developer.android.com/jetpack/compose) (BOM `2026.12.00`) con Material Design 3 y Activity Compose 1.13.0.
* **Arquitectura:** MVVM (Model-View-ViewModel) con gestión de estado (`UiState`).
    * [Lifecycle 2.11.1](https://developer.android.com/jetpack/androidx/releases/lifecycle) - `lifecycle-viewmodel-compose`, `lifecycle-runtime-compose` y `lifecycle-viewmodel-navigation3`.
* **Navegación:** [Navigation 3 (1.2.2)](https://developer.android.com/guide/navigation/navigation-3) - `navigation3-runtime` y `navigation3-ui`.
* **Red (Networking):**
    * [Retrofit 3.0.0](https://square.github.io/retrofit/) - Cliente HTTP.
    * [kotlinx.serialization 1.13.0](https://github.com/Kotlin/kotlinx.serialization) - Serialización JSON (`kotlinx-serialization-json`) junto con el plugin de Kotlin y el convertidor oficial de Retrofit (`converter-kotlinx-serialization`).
* **Imágenes:**
    * [Coil 3.5.0](https://coil-kt.github.io/coil/) - Carga asíncrona de imágenes para Compose (`coil-compose` y `coil-network-okhttp`).
* **Concurrencia:** Kotlin Coroutines & Flow.
* **Testing:** JUnit 4.13.2, AndroidX JUnit 1.3.0, Espresso 3.7.0 y Compose UI Test.

## 🧩 Estructura del Proyecto

El código sigue una estructura limpia para facilitar el mantenimiento:

```text
net.iessochoa.sergiocontreras.pcdealguien
├── network/                       # Capa de Red
│   ├── PokeApiService.kt          # Interfaz Retrofit (endpoints de PokeApi)
│   ├── RetrofitClient.kt          # Configuración de Retrofit (BASE_URL, builder)
│   └── PokeApiDtos.kt             # DTOs del JSON de la API + mapper a modelo de dominio
├── model/                         # Modelos de dominio (lo que usa la UI, ya dados)
│   ├── Pokemon.kt                 # Nombre + URL de la imagen
│   └── Generation.kt              # Generación seleccionable (id + nombre)
├── data/                          # Capa de Datos
│   └── PokemonRepository.kt       # Trae generaciones y pokemon de la API y mapea DTO -> dominio
├── ui/                            # Capa de UI (Presentación)
│   ├── components/
│   │   ├── DynamicSelectTextField.kt  # Menú desplegable para elegir la generación
│   │   └── PokemonCard.kt             # Tarjeta con imagen y nombre de un Pokémon
│   ├── theme/                     # Tema Material 3 (Color, Theme, Type)
│   ├── PokemonScreen.kt           # Composable principal con la UI
│   ├── PokemonViewModel.kt        # Lógica de negocio y llamadas asíncronas
│   └── PokemonScreenUiState.kt    # Estado de la pantalla (Loading, List, Error)
└── MainActivity.kt                # Punto de entrada
```
