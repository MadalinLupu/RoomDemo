package com.example.room_demo.data


// Repository : couche intermediaire entre le DAO et le ViewModel
// Pour l'instant il delegue tout au DAO, mais plus tard on pourrait
// ajouter un serveur distant (API) ici sans toucher au reste du code
class TaskRepository(private val taskDao: TaskDao) {

    // Toutes les taches (Flow = mise a jour automatique)
    val allTasks = taskDao.getAllTasks()

    // Inserer une tache
    suspend fun insert(task: Task) = taskDao.insert(task)

    // Mettre a jour une tache
    suspend fun update(task: Task) = taskDao.update(task)

    // Supprimer une tache
    suspend fun delete(task: Task) = taskDao.delete(task)
}