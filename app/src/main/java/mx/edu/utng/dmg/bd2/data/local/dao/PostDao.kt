package mx.edu.utng.dmg.bd2.dao

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import mx.edu.utng.dmg.bd2.entity.PostEntity

@Dao
interface PostDao {

    @Query("SELECT * FROM posts ORDER BY createdAt DESC")
    fun getAll(): Flow<List<PostEntity>>

    @Insert
    suspend fun insert(post: PostEntity): Long

    @Update
    suspend fun update(post: PostEntity): Int

    @Delete
    suspend fun delete(post: PostEntity): Int
}