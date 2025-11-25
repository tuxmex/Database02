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