package mx.edu.utng.dmg.bd2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import mx.edu.utng.dmg.bd2.entity.PostEntity
import mx.edu.utng.dmg.bd2.ui.components.PostItem
import mx.edu.utng.dmg.bd2.viewmodel.PostViewModel

@Composable
fun PostScreen(viewModel: PostViewModel = viewModel()) {
    var showDialog by remember { mutableStateOf(false) }
    var currentPost by remember { mutableStateOf<PostEntity?>(null) }
    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }

    val operationResult by viewModel.operationResult.collectAsState()

    LaunchedEffect(operationResult) {
        if (operationResult == true) {
            showDialog = false
            title = ""
            content = ""
            currentPost = null
            viewModel.resetOperationResult()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Header
        Text(
            text = "Posts",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Add Button
        Button(
            onClick = {
                currentPost = null
                title = ""
                content = ""
                showDialog = true
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Agregar Post")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Posts List
        val posts by viewModel.allPosts.collectAsState(initial = emptyList())

        if (posts.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Text("No hay posts disponibles")
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(posts) { post ->
                    PostItem(
                        post = post,
                        onEdit = {
                            currentPost = it
                            title = it.title
                            content = it.content
                            showDialog = true
                        },
                        onDelete = { viewModel.deletePost(it) }
                    )
                }
            }
        }

        // Dialog for Add/Edit
        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = { Text(if (currentPost == null) "Agregar Post" else "Editar Post") },
                text = {
                    Column {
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
                            modifier = Modifier.fillMaxWidth(),
                            maxLines = 3
                        )
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            if (currentPost == null) {
                                viewModel.insertPost(title, content)
                            } else {
                                val updatedPost = currentPost!!.copy(
                                    title = title,
                                    content = content
                                )
                                viewModel.updatePost(updatedPost)
                            }
                        },
                        enabled = title.isNotBlank() && content.isNotBlank()
                    ) {
                        Text(if (currentPost == null) "Agregar" else "Actualizar")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showDialog = false }) {
                        Text("Cancelar")
                    }
                }
            )
        }

        // Operation Result Snackbar
        operationResult?.let { success ->
            if (!success) {
                LaunchedEffect(success) {
                    viewModel.resetOperationResult()
                }
            }
        }
    }
}