package com.example.room_demo
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.room_demo.data.AppDatabase
import com.example.room_demo.data.TaskRepository
import com.example.room_demo.TaskScreen
import com.example.room_demo.TaskViewModel
import com.example.room_demo.TaskViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // 1. Obtenir l'instance unique de la base de donnees
        val database = AppDatabase.getDatabase(this)

        // 2. Creer le Repository avec le DAO
        val repository = TaskRepository(database.taskDao())

        // 3. Creer la factory pour le ViewModel
        val factory = TaskViewModelFactory(repository)

        setContent {
            MaterialTheme {
                Surface {
                    // 4. Obtenir le ViewModel via la factory
                    val viewModel: TaskViewModel = viewModel(factory = factory)

                    // 5. Afficher l'ecran
                    TaskScreen(viewModel = viewModel)
                }
            }
        }
    }
}