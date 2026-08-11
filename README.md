# SuerteCilla

<p align="center">
<img width="684" height="601" alt="logo" src="https://github.com/user-attachments/assets/be38f4fc-a3d3-489f-bd62-842032d63550" />
</p>

Aplicación Android para elegir un número al azar agitando el teléfono.

## Funciones

- Define un rango de números (desde / hasta).
- Agita el teléfono: mientras dura la sacudida, los números cambian de forma aleatoria.
- Al terminar de agitar, el número elegido se muestra en una **bola de bingo** animada.
- En **Opciones** puedes activar *Eliminar números ya salidos* para que no se repitan.
- Restablece el conjunto de números cuando quieras.
- **Acerca de** incluye una descripción y un enlace al repositorio:
  https://github.com/entreunosyceros/suertecilla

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
app/src/main/java/com/entreunosyceros/suertecilla/
├── MainActivity.kt
├── MainViewModel.kt
├── ui/
│   ├── components/BingoBall.kt
│   ├── screens/HomeScreen.kt
│   ├── screens/SettingsScreen.kt
│   └── theme/Theme.kt
└── util/
    ├── ShakeDetector.kt
    └── SettingsRepository.kt
```
