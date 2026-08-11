plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.entreunosyceros.suertecilla"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.entreunosyceros.suertecilla"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        compose = true
    }
}

tasks.register("exportSuertecillaApk") {
    group = "build"
    description = "Copia el APK debug como suertecilla.apk"
    dependsOn("assembleDebug")
    doLast {
        val debugDir = layout.buildDirectory.dir("outputs/apk/debug").get().asFile
        val built = debugDir.listFiles()
            ?.filter { it.isFile && it.name.endsWith(".apk") }
            ?.sortedByDescending { it.lastModified() }
            ?.firstOrNull { it.name != "suertecilla.apk" }
            ?: debugDir.resolve("suertecilla.apk").takeIf { it.exists() }
            ?: error("No se encontró ningún APK en ${debugDir.absolutePath}")
        val named = File(debugDir, "suertecilla.apk")
        built.copyTo(named, overwrite = true)
        built.copyTo(rootProject.file("suertecilla.apk"), overwrite = true)
        println("APK generado: ${named.absolutePath}")
        println("Copia en raíz: ${rootProject.file("suertecilla.apk").absolutePath}")
    }
}

dependencies {
    val composeBom = platform("androidx.compose:compose-bom:2024.12.01")
    implementation(composeBom)
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")
    implementation("androidx.navigation:navigation-compose:2.8.5")
    implementation("androidx.datastore:datastore-preferences:1.1.1")

    debugImplementation("androidx.compose.ui:ui-tooling")
}
