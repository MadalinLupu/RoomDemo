package com.example.room_demo.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// Entite Room : chaque instance = une ligne dans la table "tasks"
@Entity(tableName = "tasks")
data class Task(
    // Cle primaire auto-generee par Room
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    // Titre de la tache
    val title: String,

    // Est-ce que la tache est terminee ?
    val isDone: Boolean = false,

    // Date de creation (timestamp en millisecondes)
    val createdAt: Long = System.currentTimeMillis()
)