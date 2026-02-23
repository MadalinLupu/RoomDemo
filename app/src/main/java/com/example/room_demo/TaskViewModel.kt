package com.example.room_demo
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.room_demo.data.Task
import com.example.room_demo.data.TaskRepository
import kotlinx.coroutines.launch

// ViewModel : fait le lien entre les donnees (Repository) et l'ecran (UI)
// Il survit aux rotations d'ecran
class TaskViewModel(
    private val repository: TaskRepository
) : ViewModel() {

    // Liste de toutes les taches (observable par l'UI via Flow)
    val allTasks = repository.allTasks

    // Ajouter une nouvelle tache
    fun addTask(title: String) {
        // viewModelScope.launch = executer en arriere-plan (pas bloquer l'ecran)
        viewModelScope.launch {
            repository.insert(Task(title = title))
        }
    }

    // Basculer l'etat termine / non termine
    fun toggleDone(task: Task) {
        viewModelScope.launch {
            repository.update(task.copy(isDone = !task.isDone))
        }
    }

    // Supprimer une tache
    fun deleteTask(task: Task) {
        viewModelScope.launch {
            repository.delete(task)
        }
    }
}

// Factory : necessaire pour passer le Repository au ViewModel
class TaskViewModelFactory(
    private val repository: TaskRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        // Verifier que le ViewModel demande est bien TaskViewModel
        if (modelClass.isAssignableFrom(TaskViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TaskViewModel(repository) as T
        }
        throw IllegalArgumentException("ViewModel inconnu")
    }
}