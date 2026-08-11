# SuerteCilla

<p align="center">
<img width="684" height="601" alt="logo" src="https://github.com/user-attachments/assets/be38f4fc-a3d3-489f-bd62-842032d63550" />
</p>

<p align="center">
  <a href="https://developer.android.com"><img src="https://img.shields.io/badge/Platform-Android-3DDC84?logo=android&logoColor=white" alt="Platform Android"></a>
  <a href="https://kotlinlang.org"><img src="https://img.shields.io/badge/Kotlin-2.0-7F52FF?logo=kotlin&logoColor=white" alt="Kotlin"></a>
  <a href="https://developer.android.com/jetpack/compose"><img src="https://img.shields.io/badge/Jetpack%20Compose-Yes-4285F4?logo=jetpackcompose&logoColor=white" alt="Jetpack Compose"></a>
  <img src="https://img.shields.io/badge/minSdk-26-orange" alt="minSdk 26">
  <img src="https://img.shields.io/badge/targetSdk-35-blue" alt="targetSdk 35">
  <img src="https://img.shields.io/badge/version-1.0.0-brightgreen" alt="Version 1.0.0">
  <a href="https://github.com/entreunosyceros/suerte-cilla"><img src="https://img.shields.io/badge/GitHub-entreunosyceros%2Fsuerte--cilla-181717?logo=github" alt="GitHub"></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/License-GPL--3.0-blue.svg" alt="License GPL-3.0"></a>
</p>

Aplicación Android para elegir un número al azar agitando el teléfono.


## Funciones

- Define un rango de números (desde / hasta).
- Agita el teléfono: mientras dura la sacudida, los números cambian de forma aleatoria.
- Al terminar de agitar, el número elegido se muestra en una **bola de bingo** animada.
- En **Opciones** puedes activar *Eliminar números ya salidos* para que no se repitan.
- Restablece el conjunto de números cuando quieras.
- **Acerca de** incluye una descripción y un enlace al repositorio: [github.com/entreunosyceros/suerte-cilla](https://github.com/entreunosyceros/suerte-cilla)

## Requisitos

- Android Studio Ladybug o superior (o SDK 35 + JDK 17)
- Dispositivo o emulador con acelerómetro (API 26+)

## Abrir el proyecto

1. Abre Android Studio → *Open* → selecciona esta carpeta.
2. Espera a que Gradle sincronice.
3. Ejecuta la app en un dispositivo o emulador.

Desde la línea de comandos (con el wrapper):

```bash
./gradlew assembleDebug
```

El APK quedará en `app/build/outputs/apk/debug/`.

## Estructura

```
SuerteCilla/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/entreunosyceros/suertecilla/
│       │   ├── MainActivity.kt
│       │   ├── MainViewModel.kt
│       │   ├── SplashActivity.kt
│       │   ├── ui/
│       │   │   ├── components/
│       │   │   │   └── BingoBall.kt
│       │   │   ├── screens/
│       │   │   │   ├── HomeScreen.kt
│       │   │   │   └── SettingsScreen.kt   # Opciones + Acerca de
│       │   │   └── theme/
│       │   │       └── Theme.kt
│       │   └── util/
│       │       ├── SettingsRepository.kt
│       │       └── ShakeDetector.kt
│       └── res/
│           ├── drawable/
│           │   └── logo.png
│           ├── mipmap-anydpi-v26/
│           └── values/
│               ├── colors.xml
│               ├── strings.xml
│               └── themes.xml
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
├── LICENSE
└── README.md
```
