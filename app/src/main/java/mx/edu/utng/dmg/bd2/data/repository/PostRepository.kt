package mx.edu.utng.dmg.bd2.repository

import kotlinx.coroutines.flow.Flow
import mx.edu.utng.dmg.bd2.dao.PostDao
import mx.edu.utng.dmg.bd2.entity.PostEntity

class PostRepository(private val postDao: PostDao) {

    // Flow para observar cambios en tiempo real
    fun getAllPosts(): Flow<List<PostEntity>> = postDao.getAll()

    suspend fun insertPost(post: PostEntity): Boolean {
        return try {
            val result = postDao.insert(post)
            result > 0 // Retorna true si se insertó correctamente
        } catch (e: Exception) {
            false
        }
    }

    suspend fun updatePost(post: PostEntity): Boolean {
        return try {
            val result = postDao.update(post)
            result > 0 // Retorna true si se actualizó correctamente
        } catch (e: Exception) {
            false
        }
    }

    suspend fun deletePost(post: PostEntity): Boolean {
        return try {
            val result = postDao.delete(post)
            result > 0 // Retorna true si se eliminó correctamente
        } catch (e: Exception) {
            false
        }
    }
}