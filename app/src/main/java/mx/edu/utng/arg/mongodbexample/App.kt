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