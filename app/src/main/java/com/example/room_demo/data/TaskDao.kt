package com.example.room_demo.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Update
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

// DAO : contient toutes les actions possibles sur la table "tasks"
@Dao
interface TaskDao {

    // Inserer une nouvelle tache
    @Insert
    suspend fun insert(task: Task)

    // Mettre a jour une tache existante (ex: marquer comme terminee)
    @Update
    suspend fun update(task: Task)

    // Supprimer une tache
    @Delete
    suspend fun delete(task: Task)

    // Recuperer toutes les taches, triees par date (plus recentes en premier)
    // Flow = la liste se met a jour automatiquement quand les donnees changent
    @Query("SELECT * FROM tasks ORDER BY createdAt DESC")
    fun getAllTasks(): Flow<List<Task>>

    // Recuperer seulement les taches non terminees
    @Query("SELECT * FROM tasks WHERE isDone = 0 ORDER BY createdAt DESC")
    fun getActiveTasks(): Flow<List<Task>>
}