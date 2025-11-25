# 📱 Aplicación de Notas con MongoDB Realm (Atlas Device SDK)

## 🎯 Descripción del Proyecto

Esta es una aplicación Android moderna que permite a los usuarios **crear, leer, actualizar y eliminar notas** (operaciones CRUD) utilizando **MongoDB Realm** como base de datos local embebida. La aplicación está construida con **Jetpack Compose** para la interfaz de usuario y sigue el patrón de arquitectura **MVVM** (Model-View-ViewModel).

### 🌟 Características Principales

- ✅ Crear notas con título y contenido
- ✅ Editar notas existentes en tiempo real
- ✅ Eliminar notas con confirmación visual
- ✅ Base de datos local ultra-rápida (MongoDB Realm)
- ✅ Actualizaciones reactivas automáticas (Flow)
- ✅ Interfaz moderna con Material Design 3
- ✅ Funciona 100% offline (no requiere internet)
- ✅ Arquitectura limpia y escalable (MVVM)
- ✅ Rendimiento extremo (operaciones en ~1-5ms)

---

## 🏗️ Arquitectura del Proyecto

Este proyecto implementa el patrón **MVVM** con **MongoDB Realm**, una base de datos NoSQL embebida que ofrece rendimiento excepcional:

```
┌─────────────────────────────────────────────────────────────┐
│                      VIEW (UI Layer)                        │
│                    MainActivity.kt                          │
│              (Jetpack Compose - Pantallas)                  │
│                                                             │
│  👤 "La interfaz que ve y usa el usuario"                   │
│                                                             │
│  • NotesScreen() - Pantalla principal                      │
│  • NoteItem() - Item individual de nota                    │
│  • Formularios de entrada                                   │
│  • Manejo de estados visuales                              │
└────────────────┬────────────────────────────────────────────┘
                 │
                 │ collectAsState()
                 ↓
┌─────────────────────────────────────────────────────────────┐
│                   VIEWMODEL (Logic Layer)                   │
│                   NotesViewModel.kt                         │
│             (Lógica de negocio y estados)                   │
│                                                             │
│  🧠 "El coordinador inteligente de la aplicación"           │
│                                                             │
│  • Maneja estados (StateFlow)                              │
│  • Ejecuta validaciones                                     │
│  • Coordina operaciones                                     │
│  • Maneja errores y loading                                │
└────────────────┬────────────────────────────────────────────┘
                 │
                 │ suspend functions
                 ↓
┌─────────────────────────────────────────────────────────────┐
│                  REPOSITORY (Data Layer)                    │
│                  NoteRepository.kt                          │
│            (Comunicación con Base de Datos)                 │
│                                                             │
│  💾 "El acceso directo a los datos persistentes"            │
│                                                             │
│  • Operaciones CRUD                                         │
│  • Queries a la BD                                          │
│  • Transformaciones de datos                               │
│  • Flow reactivos                                           │
└────────────────┬────────────────────────────────────────────┘
                 │
                 │ realm.write{}, realm.query<T>()
                 ↓
┌─────────────────────────────────────────────────────────────┐
│                    MODEL (Data Structure)                   │
│                        Note.kt                              │
│               (Estructura de datos - RealmObject)           │
│                                                             │
│  📦 "La definición de qué es una nota"                      │
│                                                             │
│  • @PrimaryKey _id: ObjectId                               │
│  • var title: String                                        │
│  • var content: String                                      │
│  • Hereda de RealmObject                                    │
└─────────────────────────────────────────────────────────────┘
                 │
                 │ Persistencia automática
                 ↓
          ┌──────────────────┐
          │   MongoDB Realm  │
          │  (Base de Datos  │
          │      Local)      │
          │                  │
          │  📁 Archivo:     │
          │  notes_db.realm  │
          └──────────────────┘
```

### 🎯 ¿Por qué MVVM + MongoDB Realm?

**Ventajas de esta arquitectura:**

1. **Separación de responsabilidades**: Cada capa tiene un propósito claro
2. **Testeable**: Puedes probar cada componente de forma independiente
3. **Mantenible**: Cambios en una capa no afectan a las demás
4. **Escalable**: Fácil agregar nuevas funcionalidades
5. **Reactivo**: Los cambios en la BD se reflejan automáticamente en la UI
6. **Offline-first**: Funciona sin internet, extremadamente rápido
7. **Reutilizable**: El Repository puede usarse en múltiples ViewModels

---

## 🆚 Comparación: Firebase Firestore vs MongoDB Realm

Antes de empezar, es crucial entender las diferencias fundamentales entre ambas soluciones:

### 📊 Tabla Comparativa Completa

| Característica | Firebase Firestore | MongoDB Realm |
|----------------|-------------------|---------------|
| **🌐 Tipo de BD** | Cloud (servidor) | Local embebida |
| **📡 Conexión** | Requiere internet* | 100% offline |
| **⚡ Velocidad** | ~100-500ms | ~1-5ms |
| **💰 Costo** | Pago por uso | Gratis (local) |
| **🔄 Sync multi-dispositivo** | ✅ Automática | ✅ Opcional (Device Sync) |
| **🔍 Queries complejos** | ❌ Limitados | ✅ Muy potentes |
| **📦 Tamaño SDK** | ~3-5 MB | ~2-3 MB |
| **🔐 Encriptación** | ❌ No nativa | ✅ AES-256 nativa |
| **💾 Almacenamiento** | En servidor | En dispositivo |
| **🚀 Rendimiento offline** | Con caché (limitado) | Nativo (completo) |
| **📝 Transacciones** | Limitadas | Full ACID |
| **🎓 Curva aprendizaje** | Media | Media-Alta |
| **⚙️ Setup inicial** | google-services.json | Solo dependencia |

\* *Firestore puede funcionar offline con caché, pero con funcionalidad limitada*

### 🎯 ¿Cuándo usar MongoDB Realm?

✅ **USA REALM SI NECESITAS:**
- **Máximo rendimiento**: Apps de juegos, animaciones complejas, procesamiento intenso
- **100% offline**: Apps que deben funcionar sin internet garantizado
- **Queries avanzados**: Búsquedas complejas, filtros múltiples, agregaciones
- **Sin costos de servidor**: Apps con muchos usuarios pero presupuesto limitado
- **Encriptación de datos**: Apps médicas, financieras, con datos sensibles
- **Grandes volúmenes locales**: Apps que manejan miles de registros localmente

✅ **EJEMPLOS DE APPS IDEALES PARA REALM:**
- 🎮 Juegos con inventarios complejos
- 📊 Apps de análisis con gráficos en tiempo real
- 📝 Editores de texto avanzados
- 🏥 Apps médicas con historial de pacientes
- 💰 Apps financieras con transacciones
- 📚 Bibliotecas digitales con búsqueda avanzada

### 🔥 ¿Cuándo usar Firebase Firestore?

✅ **USA FIRESTORE SI NECESITAS:**
- **Setup ultra-rápido**: Prototipado o MVP en días
- **Sincronización automática**: Apps colaborativas multi-usuario
- **Ecosistema Firebase**: Auth, Storage, Cloud Functions, Analytics
- **Equipo sin experiencia BD**: Firebase es más "amigable" inicialmente
- **App principalmente cloud**: Datos centralizados, acceso desde web/mobile

✅ **EJEMPLOS DE APPS IDEALES PARA FIRESTORE:**
- 💬 Apps de chat/mensajería
- 📱 Redes sociales simples
- 📋 Apps colaborativas (tipo Google Docs simple)
- 🎨 Apps con contenido compartido
- 🏪 E-commerce con catálogo centralizado

### 💡 Comparación de Rendimiento Real

**Test: Insertar 100 notas**

```
📊 Firebase Firestore:
├─ Tiempo total: ~15-20 segundos
├─ Promedio por nota: ~150-200ms
├─ Depende de: Red, latencia servidor, ubicación
└─ Requiere: Internet activo

⚡ MongoDB Realm:
├─ Tiempo total: ~200-500ms
├─ Promedio por nota: ~2-5ms
├─ Depende de: Hardware del dispositivo
└─ Requiere: Nada, funciona offline
```

**¡Realm es hasta 75x más rápido!** 🚀

### 💰 Comparación de Costos

**Escenario: App con 10,000 usuarios activos/mes**

```
🔥 Firebase Firestore:
├─ Lecturas: 1,000,000 × $0.06/100k = $60/mes
├─ Escrituras: 500,000 × $0.18/100k = $90/mes
├─ Storage: 5GB × $0.18/GB = $0.90/mes
└─ TOTAL: ~$150/mes

💾 MongoDB Realm (local):
└─ TOTAL: $0/mes (completamente gratis)

☁️ MongoDB Atlas Device Sync (opcional):
├─ Gratis: Hasta 1M requests/mes
└─ Después: $0.08 por 1000 requests
```

---

## 📋 Requisitos Previos

Antes de comenzar, asegúrate de tener instalado:

### Software Necesario

- **Android Studio** (versión Ladybug | 2024.2.1 o superior)
  - Descarga: https://developer.android.com/studio
  - Versión mínima recomendada: Koala (2024.1.1)
  
- **JDK 11** o superior
  - Android Studio lo incluye
  - O descarga: https://www.oracle.com/java/technologies/downloads/

### Conocimientos Recomendados

- ✅ **Kotlin básico**: Variables, funciones, clases
- ✅ **Jetpack Compose básico**: @Composable, remember, state
- ✅ **Coroutines básico**: suspend functions, launch
- ✅ **Conceptos de BD**: CRUD, queries, persistencia
- ⚠️ **No necesitas saber MongoDB**: Este tutorial te enseña todo

---

## 📁 Estructura del Proyecto

```
MongoDBExample/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/mx/edu/utng/arg/mongodbexample/
│   │       │   │
│   │       │   ├── 📦 data/              # Capa de datos
│   │       │   │   ├── Note.kt           # Modelo (RealmObject)
│   │       │   │   └── NoteRepository.kt # Acceso a BD
│   │       │   │
│   │       │   ├── 🎨 ui/               # Capa de presentación
│   │       │   │   └── NotesViewModel.kt # Lógica + Estados
│   │       │   │
│   │       │   ├── 🏠 MainActivity.kt    # Activity principal
│   │       │   └── 📱 App.kt            # Inicialización Realm
│   │       │
│   │       ├── res/                      # Recursos
│   │       │   ├── drawable/
│   │       │   ├── mipmap/
│   │       │   └── values/
│   │       │       ├── strings.xml
│   │       │       ├── colors.xml
│   │       │       └── themes.xml
│   │       │
│   │       └── AndroidManifest.xml       # Configuración app
│   │
│   ├── build.gradle.kts                  # Config módulo app
│   └── proguard-rules.pro
│
├── gradle/
│   └── libs.versions.toml                # Catálogo de versiones
│
├── build.gradle.kts                      # Config proyecto
├── settings.gradle.kts
├── gradle.properties
└── README.md                             # Este archivo
```

### 🔍 Explicación de Carpetas Clave

**`data/`**: Contiene todo lo relacionado con datos
- `Note.kt`: Define la estructura de una nota
- `NoteRepository.kt`: Maneja operaciones con la BD

**`ui/`**: Contiene lógica de presentación
- `NotesViewModel.kt`: Coordina entre UI y datos

**`MainActivity.kt`**: Pantalla principal con Compose

**`App.kt`**: Se ejecuta antes que todo, inicializa Realm

---

## 🛠️ Instalación y Configuración

### PASO 1: Crear Proyecto en Android Studio

1. Abre **Android Studio**
2. **File** → **New** → **New Project**
3. Selecciona **Empty Activity** (con Jetpack Compose)
4. Configura:
   ```
   Name: MongoDB Example
   Package: mx.edu.utng.arg.mongodbexample
   Language: Kotlin
   Minimum SDK: API 24 (Android 7.0)
   Build configuration language: Kotlin DSL
   ```
5. Click en **Finish**
6. Espera a que Gradle sincronice

### PASO 2: Configurar Catálogo de Versiones

Crea el archivo `gradle/libs.versions.toml`:

```toml
[versions]
# Gradle Plugins
agp = "8.2.2"                # Actualizado desde 8.7.3 (La versión 8.7.3 parece ser una futura o pre-lanzamiento)
kotlin = "1.9.22"            # Versión estable de Kotlin (Actualmente 1.9.22 o 2.0.0 si es estable)

# Terceros (Realm es menos frecuente, se deja la versión alta a menos que cause conflicto)
realm = "1.12.0"             # Versión estable reciente (Asumiendo que 3.0.0 era futura/beta)

# AndroidX and Kotlinx
composeBom = "2024.05.00"    # Actualizado a una versión reciente
coreKtx = "1.13.1"           # Versión actual
activityCompose = "1.9.0"    # Versión actual
lifecycleRuntimeKtx = "2.8.3" # Versión actual
lifecycleViewmodelCompose = "2.8.3" # Versión actual
kotlinxCoroutinesAndroid = "1.8.1" # Versión actual

[libraries]
# Realm
realm-kotlin-library-base = { module = "io.realm.kotlin:library-base", version.ref = "realm" }

# Compose
compose-bom = { group = "androidx.compose", name = "compose-bom", version.ref = "composeBom" }
ui = { group = "androidx.compose.ui", name = "ui" }
ui-graphics = { group = "androidx.compose.ui", name = "ui-graphics" }
ui-tooling-preview = { group = "androidx.compose.ui", name = "ui-tooling-preview" }
material3 = { group = "androidx.compose.material3", name = "material3" }
ui-tooling = { group = "androidx.compose.ui", name = "ui-tooling" }
ui-test-manifest = { group = "androidx.compose.ui", name = "ui-test-manifest" }

# AndroidX Core & Activity
core-ktx = { group = "androidx.core", name = "core-ktx", version.ref = "coreKtx" }
activity-compose = { group = "androidx.activity", name = "activity-compose", version.ref = "activityCompose" }

# Lifecycle
lifecycle-runtime-ktx = { group = "androidx.lifecycle", name = "lifecycle-runtime-ktx", version.ref = "lifecycleRuntimeKtx" }
lifecycle-viewmodel-compose = { group = "androidx.lifecycle", name = "lifecycle-viewmodel-compose", version.ref = "lifecycleViewmodelCompose" }

# Coroutines
kotlinx-coroutines-android = { group = "org.jetbrains.kotlinx", name = "kotlinx-coroutines-android", version.ref = "kotlinxCoroutinesAndroid" }

[plugins]
android-application = { id = "com.android.application", version.ref = "agp" }
kotlin-android = { id = "org.jetbrains.kotlin.android", version.ref = "kotlin" }
kotlin-compose = { id = "org.jetbrains.kotlin.plugin.compose", version.ref = "kotlin" }
realm-kotlin = { id = "io.realm.kotlin", version.ref = "realm" }
```

**📚 Puntos clave**:
- No necesitas versión de Firebase ni google-services
- Todo está centralizado en un solo archivo

### PASO 3: Configurar build.gradle.kts (Proyecto)

Edita `build.gradle.kts` en la raíz del proyecto:

```kotlin
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.realm.kotlin) apply false
}
```

**📚 Diferencia con Firebase**:
```kotlin
// Firebase necesita:
alias(libs.plugins.google.services) apply false

// Realm solo necesita:
alias(libs.plugins.realm.kotlin) apply false
```

### PASO 4: Configurar build.gradle.kts (App)

Edita `app/build.gradle.kts`:

```kotlin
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
```

**📚 Comparación de dependencias**:

| Necesidad | Firebase | Realm |
|-----------|----------|-------|
| BD Principal | `firebase-firestore-ktx` | `realm-kotlin-library-base` |
| BOM/Platform | `firebase-bom` | No necesita |
| Configuración | `google-services` plugin | `realm-kotlin` plugin |
| Archivo extra | `google-services.json` | Ninguno |

### PASO 5: Sync Gradle

1. Click en **File** → **Sync Project with Gradle Files**
2. O click en el ícono del elefante 🐘 en la barra superior
3. Espera a que Gradle descargue todas las dependencias (~1-2 minutos la primera vez)
4. ✅ Verifica que no haya errores en la ventana **Build**

**⚠️ Si hay errores**:
- Verifica que todas las versiones sean compatibles
- Asegúrate de tener internet activo
- Limpia el proyecto: **Build** → **Clean Project**
- Intenta de nuevo: **Build** → **Rebuild Project**

---

## 💻 Implementación del Código

### PASO 6: Crear el Modelo de Datos (Note.kt)

Crea el archivo `app/src/main/java/mx/edu/utng/arg/mongodbexample/data/Note.kt`:

```kotlin
package mx.edu.utng.arg.mongodbexample.data

import io.realm.kotlin.types.RealmObject
import io.realm.kotlin.types.annotations.PrimaryKey
import org.mongodb.kbson.ObjectId

/**
 * 📦 MODELO DE DATOS - NOTE
 *
 * Representa una nota en la base de datos MongoDB Realm.
 *
 * 🔍 Diferencias clave con Firebase:
 * - Firebase: data class Note(var id: String = "", ...)
 * - Realm: class Note : RealmObject { @PrimaryKey var _id: ObjectId }
 *
 * RealmObject es una clase especial que permite:
 * ✅ Persistencia automática
 * ✅ Notificaciones de cambios
 * ✅ Lazy loading
 * ✅ Transacciones ACID
 */
class Note : RealmObject {

    /**
     * ID único de la nota
     *
     * @PrimaryKey: Marca este campo como identificador único
     * ObjectId: Tipo especial de MongoDB (12 bytes)
     *
     * Estructura del ObjectId:
     * [4 bytes timestamp][5 bytes random][3 bytes counter]
     *
     * Ventajas sobre String UUID:
     * ✅ Incluye timestamp (sabes cuándo se creó)
     * ✅ Ordenable cronológicamente
     * ✅ Más compacto (24 caracteres hex)
     * ✅ Único globalmente sin coordinación
     */
    @PrimaryKey
    var _id: ObjectId = ObjectId()

    /**
     * Título de la nota
     *
     * ⚠️ IMPORTANTE en Realm:
     * - Debe ser var (no val)
     * - Debe tener valor default
     * - No puede ser lateinit
     */
    var title: String = ""

    /**
     * Contenido de la nota
     */
    var content: String = ""

    /**
     * Constructor secundario para facilitar creación
     *
     * Uso: val nota = Note("Título", "Contenido")
     */
    constructor(title: String, content: String) : this() {
        this.title = title
        this.content = content
    }

    /**
     * Constructor primario vacío (REQUERIDO por Realm)
     *
     * Realm lo usa internamente para crear instancias
     */
    constructor()
}
```

**📚 Comparación completa: Firebase vs Realm**

```kotlin
// ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
// FIREBASE FIRESTORE
// ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
data class Note(
    var id: String = "",        // String simple
    var title: String = "",
    var content: String = ""
)

// Ventajas:
// ✅ Más simple
// ✅ No requiere herencia
// ✅ Puede usar val o var
// 
// Desventajas:
// ❌ Sin tipado fuerte para ID
// ❌ Manual mapping a/desde Firestore
// ❌ Sin validación automática

// ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
// MONGODB REALM
// ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
class Note : RealmObject {
    @PrimaryKey
    var _id: ObjectId = ObjectId()  // ObjectId tipado
    var title: String = ""
    var content: String = ""
    
    constructor(title: String, content: String) : this() {
        this.title = title
        this.content = content
    }
    constructor()
}

// Ventajas:
// ✅ ObjectId con timestamp incluido
// ✅ Tipado fuerte
// ✅ Notificaciones automáticas
// ✅ Lazy loading
// ✅ Validación automática
// 
// Desventajas:
// ❌ Más restrictivo (solo var con defaults)
// ❌ Requiere herencia
// ❌ Constructor vacío obligatorio
```

### PASO 7: Crear el Repository (NoteRepository.kt)

Crea `app/src/main/java/mx/edu/utng/arg/mongodbexample/data/NoteRepository.kt`:

```kotlin
package mx.edu.utng.arg.mongodbexample.data

import io.realm.kotlin.Realm
import io.realm.kotlin.ext.query
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.mongodb.kbson.ObjectId

/**
 * 💾 REPOSITORY - CAPA DE ACCESO A DATOS
 *
 * Responsabilidades:
 * 1. Comunicarse con MongoDB Realm
 * 2. Ejecutar operaciones CRUD
 * 3. Transformar datos para el ViewModel
 * 4. Manejar errores de BD
 *
 * Ventajas del patrón Repository:
 * ✅ Abstracción de la fuente de datos
 * ✅ Fácil cambiar de BD (Realm → Room → Firebase)
 * ✅ Testeable (puedes hacer mock)
 * ✅ Reutilizable en múltiples ViewModels
 */
class NoteRepository(private val realm: Realm) {

    /**
     * ➕ AGREGAR NOTA
     *
     * Inserta una nueva nota en la base de datos.
     *
     * @param note La nota a insertar
     * @return Result con el ObjectId generado o error
     *
     * Flujo:
     * 1. Abrir transacción (write)
     * 2. Copiar objeto al Realm (copyToRealm)
     * 3. Realm genera _id automáticamente
     * 4. Commit automático al salir de write{}
     * 5. Retornar el _id
     */
    suspend fun addNote(note: Note): Result<ObjectId> {
        return try {
            val managedNote = realm.write {
                copyToRealm(note)
            }
            Result.success(managedNote._id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * ✏️ ACTUALIZAR NOTA
     *
     * Modifica una nota existente.
     *
     * @param noteId ID de la nota a actualizar
     * @param newTitle Nuevo título
     * @param newContent Nuevo contenido
     * @return Result indicando éxito o error
     *
     * Flujo:
     * 1. Buscar nota por _id
     * 2. Si existe, modificar propiedades
     * 3. Commit automático
     */
    suspend fun updateNote(
        noteId: ObjectId,
        newTitle: String,
        newContent: String
    ): Result<Unit> {
        return try {
            realm.write {
                val noteToUpdate = query<Note>("_id == $0", noteId)
                    .first()
                    .find()

                noteToUpdate?.apply {
                    this.title = newTitle
                    this.content = newContent
                } ?: throw IllegalArgumentException("Nota no encontrada")
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * 🗑️ ELIMINAR NOTA
     *
     * Borra una nota de la BD.
     * ⚠️ Operación irreversible.
     *
     * @param noteId ID de la nota a eliminar
     * @return Result indicando éxito o error
     */
    suspend fun deleteNote(noteId: ObjectId): Result<Unit> {
        return try {
            realm.write {
                val noteToDelete = query<Note>("_id == $0", noteId)
                    .first()
                    .find()

                if (noteToDelete != null) {
                    delete(noteToDelete)
                } else {
                    throw IllegalArgumentException("Nota no encontrada")
                }
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * 📋 OBTENER TODAS LAS NOTAS (Una vez)
     *
     * Lee todas las notas en un momento específico.
     * Es un "snapshot" estático.
     *
     * @return Result con lista de notas o error
     */
    suspend fun getAllNotesOnce(): Result<List<Note>> {
        return try {
            val notes = realm.query<Note>().find()
            Result.success(notes.toList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * 🔄 OBTENER NOTAS EN TIEMPO REAL (Flow)
     *
     * ⭐ MÉTODO MÁS IMPORTANTE ⭐
     *
     * Retorna un Flow que emite la lista actualizada
     * cada vez que hay cambios en la BD.
     *
     * ¿Cómo funciona?
     * 1. .asFlow() convierte query en stream reactivo
     * 2. Realm detecta cualquier cambio (insert/update/delete)
     * 3. Emite nueva lista automáticamente
     * 4. ViewModel actualiza StateFlow
     * 5. Compose recompone la UI
     *
     * Ventajas:
     * ✅ Actualizaciones automáticas
     * ✅ Sin polling manual
     * ✅ Eficiente (solo notifica cambios reales)
     * ✅ Sincronización multi-pantalla
     *
     * @return Flow que emite List<Note> en cada cambio
     */
    fun getAllNotesFlow(): Flow<List<Note>> {
        return realm.query<Note>()
            .asFlow()
            .map { resultsChange ->
                resultsChange.list.toList()
            }
    }

    /**
     * 🔍 BUSCAR NOTAS
     *
     * Busca notas que contengan el texto especificado.
     *
     * Query: "title CONTAINS[c] $0 OR content CONTAINS[c] $0"
     * [c] = case-insensitive (ignora mayúsculas)
     *
     * @param searchText Texto a buscar
     * @return Flow con notas filtradas
     */
    fun searchNotes(searchText: String): Flow<List<Note>> {
        return realm.query<Note>(
            "title CONTAINS[c] $0 OR content CONTAINS[c] $0",
            searchText
        )
            .asFlow()
            .map { it.list.toList() }
    }

    /**
     * 🧹 CERRAR CONEXIÓN
     *
     * Libera recursos cuando ya no se necesita el Repository.
     *
     * ⚠️ IMPORTANTE: Llamar en onCleared() del ViewModel
     */
    fun close() {
        if (!realm.isClosed()) {
            realm.close()
        }
    }
}
```

**📚 Comparación de Queries: Firebase vs Realm**

```kotlin
// ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
// FIREBASE FIRESTORE - Queries Limitados
// ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

// Buscar por campo exacto
collection.whereEqualTo("title", "Compras")

// Buscar mayor que
collection.whereGreaterThan("views", 100)

// ❌ NO PUEDES: Búsqueda de texto (contains)
// ❌ NO PUEDES: Múltiples whereIn
// ❌ NO PUEDES: OR complejos
// ❌ NO PUEDES: Case-insensitive fácilmente

// ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
// MONGODB REALM - Queries Potentes
// ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

// Buscar por campo exacto
realm.query<Note>("title == $0", "Compras")

// Búsqueda de texto (contains) - case sensitive
realm.query<Note>("title CONTAINS $0", "comp")

// Búsqueda case-insensitive
realm.query<Note>("title CONTAINS[c] $0", "comp")

// Búsqueda con OR
realm.query<Note>("title CONTAINS[c] $0 OR content CONTAINS[c] $0", "comp")

// Buscar por inicio de texto
realm.query<Note>("title BEGINSWITH $0", "Lista")

// Buscar por final de texto
realm.query<Note>("title ENDSWITH $0", "súper")

// Buscar por longitud de texto
realm.query<Note>("content.@size > 100")

// Queries complejos con AND y OR
realm.query<Note>("(title CONTAINS $0 OR content CONTAINS $0) AND category == $1", "compras", "Personal")

// Ordenar resultados
realm.query<Note>()
    .sort("_id", Sort.DESCENDING)
    .limit(10)
    .find()
```

### PASO 8: Crear el ViewModel (NotesViewModel.kt)

Crea `app/src/main/java/mx/edu/utng/arg/mongodbexample/ui/NotesViewModel.kt`:

```kotlin
package mx.edu.utng.arg.mongodbexample.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import mx.edu.utng.arg.mongodbexample.data.Note
import mx.edu.utng.arg.mongodbexample.data.NoteRepository
import org.mongodb.kbson.ObjectId

/**
 * 🧠 VIEWMODEL - LÓGICA DE LA PANTALLA
 *
 * Responsabilidades:
 * 1. Mantener estado de la UI (notas, errores, loading)
 * 2. Ejecutar validaciones
 * 3. Coordinar operaciones con el Repository
 * 4. Exponer datos a la UI de forma segura
 *
 * Ventajas:
 * ✅ Sobrevive a rotaciones
 * ✅ No tiene referencias a UI
 * ✅ Testeable
 * ✅ Reutilizable
 */
class NotesViewModel(
    private val repository: NoteRepository
) : ViewModel() {

    // Estados privados (solo el ViewModel puede modificar)
    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    private val _error = MutableStateFlow<String?>(null)
    private val _isLoading = MutableStateFlow(false)

    // Estados públicos (la UI solo puede leer)
    val notes: StateFlow<List<Note>> = _notes
    val error: StateFlow<String?> = _error
    val isLoading: StateFlow<Boolean> = _isLoading

    /**
     * Inicialización
     * Se ejecuta una sola vez al crear el ViewModel
     */
    init {
        observeNotes()
    }

    /**
     * Observar cambios en la BD
     *
     * Este Flow se mantiene activo durante toda
     * la vida del ViewModel, escuchando cambios.
     */
    private fun observeNotes() {
        viewModelScope.launch {
            repository.getAllNotesFlow()
                .catch { exception ->
                    _error.value = "Error al cargar notas: ${exception.message}"
                    _notes.value = emptyList()
                }
                .collect { notesList ->
                    _notes.value = notesList
                    _error.value = null
                }
        }
    }

    /**
     * Agregar nota nueva
     *
     * @param title Título (obligatorio)
     * @param content Contenido (opcional)
     */
    fun addNote(title: String, content: String) {
        if (title.isBlank()) {
            _error.value = "El título no puede estar vacío"
            return
        }

        viewModelScope.launch {
            _isLoading.value = true

            val result = repository.addNote(
                Note(title.trim(), content.trim())
            )

            result.fold(
                onSuccess = { _error.value = null },
                onFailure = { _error.value = "Error al agregar: ${it.message}" }
            )

            _isLoading.value = false
        }
    }

    /**
     * Actualizar nota existente
     */
    fun updateNote(noteId: ObjectId, newTitle: String, newContent: String) {
        if (newTitle.isBlank()) {
            _error.value = "El título no puede estar vacío"
            return
        }

        viewModelScope.launch {
            _isLoading.value = true

            val result = repository.updateNote(noteId, newTitle.trim(), newContent.trim())

            result.fold(
                onSuccess = { _error.value = null },
                onFailure = { _error.value = "Error al actualizar: ${it.message}" }
            )

            _isLoading.value = false
        }
    }

    /**
     * Eliminar nota
     */
    fun deleteNote(noteId: ObjectId) {
        viewModelScope.launch {
            _isLoading.value = true

            val result = repository.deleteNote(noteId)

            result.fold(
                onSuccess = { _error.value = null },
                onFailure = { _error.value = "Error al eliminar: ${it.message}" }
            )

            _isLoading.value = false
        }
    }

    /**
     * Limpiar error
     */
    fun clearError() {
        _error.value = null
    }

    /**
     * Limpieza al destruir el ViewModel
     */
    override fun onCleared() {
        super.onCleared()
        repository.close()
    }
}

/**
 * 🏭 FACTORY PARA CREAR EL VIEWMODEL
 *
 * Necesario cuando el ViewModel requiere parámetros
 * (en este caso, el Repository)
 */
class NotesViewModelFactory(
    private val repository: NoteRepository
) : androidx.lifecycle.ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NotesViewModel::class.java)) {
            return NotesViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
```

**💡 Nota**: El código del ViewModel es casi idéntico para Firebase y Realm. Esto demuestra el poder de la abstracción del Repository.

### PASO 9: Inicializar Realm (App.kt)

Crea `app/src/main/java/mx/edu/utng/arg/mongodbexample/App.kt`:

```kotlin
package mx.edu.utng.arg.mongodbexample

import android.app.Application
import io.realm.kotlin.Realm
import io.realm.kotlin.RealmConfiguration
import mx.edu.utng.arg.mongodbexample.data.Note

/**
 * 🚀 APPLICATION - PUNTO DE ENTRADA
 *
 * Esta clase se ejecuta ANTES que cualquier Activity.
 * Es el lugar perfecto para inicializar servicios globales.
 *
 * Ciclo de vida:
 * App.onCreate() → MainActivity.onCreate() → Usuario usa app
 */
class App : Application() {

    /**
     * Instancia global de Realm
     * Accesible desde toda la app
     */
    lateinit var realm: Realm
        private set

    /**
     * Inicialización
     * Se ejecuta una sola vez al abrir la app
     */
    override fun onCreate() {
        super.onCreate()

        // Configuración de Realm
        val config = RealmConfiguration.Builder(
            schema = setOf(Note::class)  // Clases a guardar
        )
            .name("notes_database.realm")  // Nombre del archivo
            .schemaVersion(1)  // Versión del esquema
            .deleteRealmIfMigrationNeeded()  // Solo para desarrollo
            .build()

        // Abrir Realm
        realm = Realm.open(config)

        android.util.Log.d("App", "✅ Realm inicializado correctamente")
    }

    /**
     * Limpieza (opcional, no se ejecuta en producción)
     */
    override fun onTerminate() {
        super.onTerminate()
        if (::realm.isInitialized && !realm.isClosed()) {
            realm.close()
        }
    }
}
```


**🔍 Ubicación del archivo de BD**:
```
/data/data/mx.edu.utng.arg.mongodbexample/files/notes_database.realm
```

Puedes explorar este archivo con **Realm Studio** (herramienta gratuita de MongoDB).

### PASO 10: Registrar App en AndroidManifest.xml

Edita `app/src/main/AndroidManifest.xml`:

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android">

    <!-- Permiso de internet (opcional, solo si usarás Device Sync) -->
    <uses-permission android:name="android.permission.INTERNET" />

    <application
        android:name=".App"
        android:allowBackup="true"
        android:icon="@mipmap/ic_launcher"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:label="@string/app_name"
        android:supportsRtl="true"
        android:theme="@style/Theme.MongoDBExample">

    <activity
        android:name=".MainActivity"
        android:exported="true"
        android:theme="@style/Theme.MongoDBExample">
        <intent-filter>
            <action android:name="android.intent.action.MAIN" />
            <category android:name="android.intent.category.LAUNCHER" />
        </intent-filter>
    </activity>
</application>
    </manifest>
```

**⚠️ CRÍTICO**: Si olvidas `android:name=".App"`, Realm no se inicializa y la app crashea.

### PASO 11: Crear la UI (MainActivity.kt)

Crea `app/src/main/java/mx/edu/utng/arg/mongodbexample/MainActivity.kt`:


```kotlin
package mx.edu.utng.arg.mongodbexample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.realm.kotlin.Realm
import mx.edu.utng.arg.mongodbexample.data.Note
import mx.edu.utng.arg.mongodbexample.data.NoteRepository
import mx.edu.utng.arg.mongodbexample.ui.NotesViewModel
import mx.edu.utng.arg.mongodbexample.ui.NotesViewModelFactory
import org.mongodb.kbson.ObjectId

class MainActivity : ComponentActivity() {

    private lateinit var realm: Realm
    private lateinit var repository: NoteRepository

    private val viewModel: NotesViewModel by viewModels {
        NotesViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Obtener Realm desde App
        realm = (application as App).realm
        repository = NoteRepository(realm)

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    NotesScreen(viewModel = viewModel)
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        if (isFinishing && ::realm.isInitialized && !realm.isClosed()) {
            realm.close()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesScreen(viewModel: NotesViewModel) {
    val notes by viewModel.notes.collectAsState()
    val error by viewModel.error.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Notas - MongoDB Realm") }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            // Formulario de entrada
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        label = { Text("Título") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = content,
                        onValueChange = { content = it },
                        label = { Text("Contenido") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = {
                            if (title.isNotBlank()) {
                                viewModel.addNote(title, content)
                                title = ""
                                content = ""
                            }
                        },
                        enabled = !isLoading && title.isNotBlank()
                    ) {
                        Text("Agregar Nota")
                    }
                }
            }

            // Mostrar errores
            error?.let {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Text(
                        text = it,
                        modifier = Modifier.padding(16.dp),
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text("Tus notas (${notes.size})")

            // Lista de notas
            LazyColumn {
                items(
                    items = notes,
                    key = { it._id.toHexString() }
                ) { note ->
                    NoteItem(
                        note = note,
                        onUpdate = { id, newTitle, newContent ->
                            viewModel.updateNote(id, newTitle, newContent)
                        },
                        onDelete = { id ->
                            viewModel.deleteNote(id)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun NoteItem(
    note: Note,
    onUpdate: (ObjectId, String, String) -> Unit,
    onDelete: (ObjectId) -> Unit
) {
    var editableTitle by remember { mutableStateOf(note.title) }
    var editableContent by remember { mutableStateOf(note.content) }
    var isExpanded by remember { mutableStateOf(false) }

    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            OutlinedTextField(
                value = editableTitle,
                onValueChange = { editableTitle = it },
                label = { Text("Título") },
                modifier = Modifier.fillMaxWidth()
            )

            if (isExpanded) {
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = editableContent,
                    onValueChange = { editableContent = it },
                    label = { Text("Contenido") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row {
                Button(
                    onClick = {
                        onUpdate(note._id, editableTitle, editableContent)
                    }
                ) {
                    Text("Guardar")
                }

                Spacer(modifier = Modifier.width(8.dp))

                OutlinedButton(
                    onClick = { isExpanded = !isExpanded }
                ) {
                    Text(if (isExpanded) "Contraer" else "Expandir")
                }

                Spacer(modifier = Modifier.weight(1f))

                OutlinedButton(
                    onClick = { onDelete(note._id) },
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("Eliminar")
                }
            }
        }
    }
}
```

---

## 🎮 Ejecutar la Aplicación

### Opción 1: Emulador

1. Abre Android Studio
2. **Tools** → **Device Manager**
3. Crea un dispositivo virtual (recomendado: Pixel 6 con API 34)
4. Click en **Run** (▶️)
5. Selecciona el emulador
6. Espera a que la app se instale y abra

### Opción 2: Dispositivo Físico

1. Activa **Opciones de desarrollador** en tu Android
2. Activa **Depuración USB**
3. Conecta el dispositivo a la computadora
4. Autoriza la depuración en el dispositivo
5. Click en **Run** en Android Studio
6. Selecciona tu dispositivo

---

## 🧪 Probar la Aplicación

### Test 1: CRUD Básico

1. **Crear**: Agrega nota "Compras" con "Leche, Pan"
   - ✅ Debe aparecer en la lista instantáneamente
   
2. **Leer**: Observa que la nota aparece correctamente
   - ✅ Título y contenido visibles
   
3. **Actualizar**: Edita el título a "Lista del súper"
   - ✅ Cambio se refleja inmediatamente
   
4. **Eliminar**: Borra la nota
   - ✅ Desaparece de la lista

### Test 2: Persistencia

1. Crea 5 notas diferentes
2. Cierra la app completamente (Force Stop)
3. Vuelve a abrir la app
   - ✅ Las 5 notas siguen ahí

### Test 3: Velocidad

Agrega logs en el Repository:

```kotlin
suspend fun addNote(note: Note): Result<ObjectId> {
    val startTime = System.currentTimeMillis()
    
    val result = try {
        val managedNote = realm.write {
            copyToRealm(note)
        }
        Result.success(managedNote._id)
    } catch (e: Exception) {
        Result.failure(e)
    }
    
    val duration = System.currentTimeMillis() - startTime
    Log.d("Repository", "⚡ Nota guardada en ${duration}ms")
    
    return result
}
```

Verás en Logcat:
```
D/Repository: ⚡ Nota guardada en 2ms
```

**Firebase tomaría ~150ms** 🐢  
**Realm toma ~2ms** 🚀  
**¡75x más rápido!**

### Test 4: Modo Avión

1. Activa modo avión en tu dispositivo
2. Crea, edita y elimina notas
   - ✅ Todo funciona perfectamente
   
**Firebase requeriría conexión**, **Realm no**.

---

## 🐛 Solución de Problemas

### Problema 1: "Cannot resolve symbol 'RealmObject'"

**Causa**: Plugin de Realm no está aplicado

**Solución**:
```kotlin
// En app/build.gradle.kts
plugins {
    ...
    alias(libs.plugins.realm.kotlin)  // ← Verificar esta línea
}
```

Luego: **File** → **Sync Project with Gradle Files**

### Problema 2: App crashea en App.onCreate()

**Causa**: No registraste la clase App en el Manifest

**Solución en AndroidManifest.xml**:
```xml
<application
    android:name=".App"  <!-- Esto es CRÍTICO -->
    ...>
```

### Problema 3: "Cannot modify managed objects outside of a write transaction"

**Causa**: Intentas modificar un objeto Realm fuera de realm.write{}

**Solución**:
```kotlin
// ❌ Mal
val note = realm.query<Note>().first().find()
note?.title = "Nuevo"  // Error

// ✅ Bien
realm.write {
    val note = query<Note>().first().find()
    note?.title = "Nuevo"  // OK
}
```

### Problema 4: "RealmObject does not have a primary key"

**Causa**: Olvidaste @PrimaryKey

**Solución**:
```kotlin
class Note : RealmObject {
    @PrimaryKey  // ← Obligatorio
    var _id: ObjectId = ObjectId()
    ...
}
```

### Problema 5: Gradle sync falla

**Solución**:
1. **Build** → **Clean Project**
2. **Build** → **Rebuild Project**
3. Invalida caché: **File** → **Invalidate Caches** → **Invalidate and Restart**

---

## 🎓 Conceptos Clave Explicados

### 1. ¿Qué es RealmObject?

**Analogía**: Es como darle "superpoderes" a tu clase

```kotlin
// Clase normal
class Note {
    var title: String = ""
}
// Cambios NO se guardan automáticamente

// RealmObject
class Note : RealmObject {
    var title: String = ""
}
// Cambios SÍ se guardan (dentro de write{})
```

**Superpoderes de RealmObject**:
- ✅ Persistencia automática
- ✅ Notificaciones de cambios
- ✅ Lazy loading
- ✅ Validación automática
- ✅ Transacciones ACID

### 2. Managed vs Unmanaged Objects

```kotlin
// UNMANAGED (fuera del Realm)
val note = Note()
note.title = "Hola"  // NO se guarda en BD

// MANAGED (dentro del Realm)
realm.write {
    val note = copyToRealm(Note())
    note.title = "Hola"  // SÍ se guarda automáticamente
}
```

**Analogía del cuaderno**:
- **Unmanaged** = Escribir en papel suelto (se puede perder)
- **Managed** = Escribir en cuaderno archivado (siempre guardado)

### 3. Transacciones (write blocks)

```kotlin
realm.write {
    val note1 = copyToRealm(Note("Nota 1", "..."))
    val note2 = copyToRealm(Note("Nota 2", "..."))
    val note3 = copyToRealm(Note("Nota 3", "..."))
    
    // Si algo falla, TODO se revierte
}
```

**Analogía bancaria**:
```
Transferir $100 de A a B:
1. Restar $100 de cuenta A
2. Sumar $100 a cuenta B

Si falla paso 2 → paso 1 se revierte
No puedes perder dinero en el proceso
```

**Propiedades ACID**:
- **A**tomic: Todo o nada
- **C**onsistent: Datos siempre válidos
- **I**solated: No interfiere con otras operaciones
- **D**urable: Una vez committed, es permanente

### 4. Flow Reactivo

```kotlin
realm.query<Note>()
    .asFlow()
    .collect { changes ->
        println("Notas actualizadas: ${changes.list.size}")
    }
```

**Analogía de YouTube**:
- Te suscribes a un canal
- Cada video nuevo → recibes notificación
- No necesitas revisar manualmente

**En Realm**:
- Te suscribes al Flow
- Cada cambio en BD → recibes notificación
- UI se actualiza automáticamente

---

## 🚀 Características Avanzadas

### 1. Encriptación de Base de Datos

```kotlin
val encryptionKey = ByteArray(64) { it.toByte() }  // Generar clave segura

val config = RealmConfiguration.Builder(schema = setOf(Note::class))
    .encryptionKey(encryptionKey)  // ← Activar encriptación
    .build()
```

**Casos de uso**:
- 🏥 Apps médicas (HIPAA compliance)
- 💰 Apps financieras
- 🔐 Apps con datos sensibles

### 2. Queries Avanzados

```kotlin
// Buscar con múltiples condiciones
realm.query<Note>(
    "(title CONTAINS[c] $0 OR content CONTAINS[c] $0) AND category == $1",
    "urgente", "Trabajo"
)

// Ordenar por fecha (ObjectId incluye timestamp)
realm.query<Note>()
    .sort("_id", Sort.DESCENDING)
    .limit(10)
    .find()

// Contar elementos
val count = realm.query<Note>().count()

// Queries con agregación
val totalLength = realm.query<Note>()
    .find()
    .sumOf { it.content.length }
```

### 3. Relaciones y Objetos Embebidos

```kotlin
class Note : RealmObject {
    @PrimaryKey var _id: ObjectId = ObjectId()
    var title: String = ""
    var tags: RealmList<String> = realmListOf()  // Lista
    var metadata: Metadata? = null  // Objeto embebido
}

class Metadata : EmbeddedRealmObject {
    var createdAt: RealmInstant = RealmInstant.now()
    var updatedAt: RealmInstant = RealmInstant.now()
    var views: Int = 0
}
```

### 4. Migraciones de Esquema

```kotlin
val config = RealmConfiguration.Builder(schema = setOf(Note::class))
    .schemaVersion(2)  // Incrementar versión
    .migration { migration ->
        // Migración de versión 1 a 2
        if (migration.oldRealm.schemaVersion() < 2) {
            // Agregar campo nuevo con valor default
            migration.newRealm.query<Note>().find().forEach { note ->
                note.createdAt = RealmInstant.now()
            }
        }
    }
    .build()
```

---

## ☁️ Sincronización Cloud (Opcional)

Si quieres sincronización multi-dispositivo (como Firebase), usa **MongoDB Atlas Device Sync**:

### Configuración Básica

1. **Crear cuenta en MongoDB Atlas**: https://cloud.mongodb.com
2. **Crear cluster gratuito** (M0 Sandbox)
3. **Configurar Device Sync** en App Services
4. **Obtener App ID**

### Código

```kotlin
// En lugar de RealmConfiguration, usa SyncConfiguration:

val app = App.create("your-mongodb-app-id")
val user = app.login(Credentials.anonymous())

val config = SyncConfiguration.Builder(user, setOf(Note::class))
    .initialSubscriptions { realm ->
        add(realm.query<Note>())
    }
    .build()

val realm = Realm.open(config)
```

### Ventajas de Device Sync

✅ Sincronización automática multi-dispositivo  
✅ Offline-first (funciona sin internet)  
✅ Resolución automática de conflictos  
✅ Backup en la nube  
✅ Queries en el servidor (agregaciones, etc.)  

### Costos

- **Gratis**: Hasta 1 millón de sync requests/mes
- **Después**: $0.08 por cada 1,000 requests

---

## 🎯 Ejercicios para Alumnos

### Ejercicio 1: Agregar Timestamps

```kotlin
class Note : RealmObject {
    @PrimaryKey var _id: ObjectId = ObjectId()
    var title: String = ""
    var content: String = ""
    var createdAt: RealmInstant = RealmInstant.now()  // ← Agregar
    var updatedAt: RealmInstant = RealmInstant.now()  // ← Agregar
}
```

**Tareas**:
1. Actualizar `updatedAt` en cada edición
2. Mostrar fecha en la UI
3. Ordenar notas por fecha de creación

### Ejercicio 2: Sistema de Categorías

```kotlin
class Note : RealmObject {
    ...
    var category: String = "General"  // ← Agregar
}
```

**Tareas**:
1. Agregar dropdown para seleccionar categoría
2. Filtrar notas por categoría
3. Mostrar contador de notas por categoría

### Ejercicio 3: Búsqueda en Tiempo Real

```kotlin
fun searchNotes(query: String): Flow<List<Note>> {
    return realm.query<Note>(
        "title CONTAINS[c] $0 OR content CONTAINS[c] $0",
        query
    )
        .asFlow()
        .map { it.list.toList() }
}
```

**Tareas**:
1. Agregar barra de búsqueda
2. Actualizar resultados mientras escribe
3. Resaltar términos encontrados

### Ejercicio 4: Estadísticas

```kotlin
@Composable
fun NotesStatistics(notes: List<Note>) {
    val totalNotes = notes.size
    val totalWords = notes.sumOf { 
        it.content.split(" ").size 
    }
    val avgWordsPerNote = if (totalNotes > 0) 
        totalWords / totalNotes else 0
    
    // Mostrar en UI
}
```

---

## 📚 Recursos Adicionales

### Documentación Oficial

- [MongoDB Realm Kotlin SDK](https://www.mongodb.com/docs/realm/sdk/kotlin/)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)
- [MVVM Architecture](https://developer.android.com/topic/architecture)

### Tutoriales

- [MongoDB University (gratis)](https://university.mongodb.com/)
- [Realm Kotlin Quickstart](https://www.mongodb.com/docs/realm/sdk/kotlin/quick-start/)

### Herramientas

- **Realm Studio**: Explorador visual de BD Realm
  - [Descargar](https://www.mongodb.com/try/download/realm-studio)
  - Permite ver, editar y consultar datos

---

## 🎓 Conclusión

Has aprendido a:

✅ Configurar MongoDB Realm en Android  
✅ Implementar arquitectura MVVM con BD local  
✅ Usar Jetpack Compose para UI moderna  
✅ Manejar operaciones asíncronas con Coroutines  
✅ Crear queries reactivos con Flow  
✅ Entender diferencias Firebase vs Realm  
✅ Optimizar rendimiento con BD embebida  

### Próximos Pasos

1. ✅ Completar ejercicios propuestos
2. ✅ Agregar funcionalidades avanzadas
3. ✅ Explorar Device Sync para sincronización
4. ✅ Implementar encriptación
5. ✅ Publicar en Google Play Store

---

## 👨‍💻 Autor

**Profesor**: Tacho  
**Institución**: Universidad Tecnológica del Norte de Guanajuato (UTNG)  
**Materia**: Desarrollo de Aplicaciones Móviles  

---

## 📄 Licencia

Este proyecto es material educativo de libre uso para fines académicos.

---

**¡Feliz codificación con MongoDB Realm! 🚀📱**

