package mx.edu.utng.dmg.bd2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import mx.edu.utng.dmg.bd2.dao.PostDao
import mx.edu.utng.dmg.bd2.repository.PostRepository
import mx.edu.utng.dmg.bd2.ui.screens.PostScreen
import mx.edu.utng.dmg.bd2.ui.theme.BD2Theme
import mx.edu.utng.dmg.bd2.viewmodel.PostViewModel
import mx.edu.utng.dmg.bd2.data.database.AppDatabase
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel

@Preview(showBackground = true)
@Composable
fun PostScreenPreview() {
    PostScreen(viewModel = viewModel {  } )
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = AppDatabase.getInstance(this)
        val postDao: PostDao = database.postDao()
        val repository = PostRepository(postDao)
        val viewModel = PostViewModel(repository)

        setContent {
            BD2Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PostScreen(viewModel = viewModel)
                }
            }
        }
    }
}