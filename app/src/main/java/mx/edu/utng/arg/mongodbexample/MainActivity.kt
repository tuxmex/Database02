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