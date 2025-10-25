package mx.edu.utng.dmg.bd2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import mx.edu.utng.dmg.bd2.repository.PostRepository
import mx.edu.utng.dmg.bd2.entity.PostEntity
import java.util.UUID

class PostViewModel(private val repository: PostRepository) : ViewModel() {

    // Ya no necesitamos MutableStateFlow porque usamos el Flow del DAO directamente
    private val _allPosts = MutableStateFlow<List<PostEntity>>(emptyList())
    val allPosts: StateFlow<List<PostEntity>> = _allPosts

    private val _operationResult = MutableStateFlow<Boolean?>(null)
    val operationResult: StateFlow<Boolean?> = _operationResult

    init {
        loadAllPosts()
    }

    fun loadAllPosts() {
        viewModelScope.launch {
            // Recoger el Flow del repository
            repository.getAllPosts().collect { posts ->
                _allPosts.value = posts
            }
        }
    }

    fun insertPost(title: String, content: String) {
        viewModelScope.launch {
            try {
                val newPost = PostEntity(
                    id = 0, // El id es autoincremental
                    title = title,
                    content = content,
                )
                val success = repository.insertPost(newPost)
                _operationResult.value = success
                // No necesitamos llamar loadAllPosts() porque el Flow se actualiza automáticamente
            } catch (e: Exception) {
                _operationResult.value = false
            }
        }
    }

    fun updatePost(post: PostEntity) {
        viewModelScope.launch {
            try {
                val success = repository.updatePost(post)
                _operationResult.value = success
            } catch (e: Exception) {
                _operationResult.value = false
            }
        }
    }

    fun deletePost(post: PostEntity) {
        viewModelScope.launch {
            try {
                val success = repository.deletePost(post)
                _operationResult.value = success
            } catch (e: Exception) {
                _operationResult.value = false
            }
        }
    }

    fun resetOperationResult() {
        _operationResult.value = null
    }
}