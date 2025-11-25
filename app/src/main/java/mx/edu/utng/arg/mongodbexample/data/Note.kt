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