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