plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.realm.kotlin)
}

android {
    namespace = "mx.edu.utng.arg.mongodbexample"
    compileSdk = 34

    defaultConfig {
        applicationId = "mx.edu.utng.arg.mongodbexample"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
        // Si usas AGP < 8.2 y tienes el problema del plugin de Compose,
        // verifica que tu versión del Kotlin Compiler Extension esté aquí:
        // freeCompilerArgs += listOf("-Xallow-result-return-type")
    }
    buildFeatures {
        // Esta línea es la que ACTIVA el soporte de Compose en Android Gradle Plugin.
        compose = true
    }

    // Configuración para el compilador de Compose
    composeOptions {
        // Si el problema persiste, ajusta esta versión para que coincida con tu versión de Kotlin
        // Ejemplo: si kotlin es 1.9.22, esto debe ser 1.5.8 o 1.5.10 (Versiones de Compiler Extension)
        // kotlinCompilerExtensionVersion = "1.5.8"
        kotlinCompilerExtensionVersion = "1.5.8"
    }
}

dependencies {
    // MongoDB Realm
    implementation(libs.realm.kotlin.library.base)

    // Compose BOM + componentes (Compose BOM ya maneja la compatibilidad)
    implementation(platform(libs.compose.bom))
    implementation(libs.ui)
    implementation(libs.ui.graphics)
    implementation(libs.ui.tooling.preview)
    implementation(libs.material3)
    implementation(libs.activity.compose)

    // Lifecycle (ViewModel + Runtime)
    implementation(libs.lifecycle.runtime.ktx)
    implementation(libs.lifecycle.viewmodel.compose)

    // Coroutines
    implementation(libs.kotlinx.coroutines.android)

    // Core Android
    implementation(libs.core.ktx)
    // implementation(libs.foundation) <- Esta dependencia no estaba definida, la he quitado del comentario.

    // Herramientas de debug
    debugImplementation(libs.ui.tooling)
    debugImplementation(libs.ui.test.manifest)
}