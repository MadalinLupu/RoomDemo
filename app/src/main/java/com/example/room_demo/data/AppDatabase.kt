package com.example.room_demo.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// Point d'entree de Room : declare les tables et la version
@Database(entities = [Task::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    // Room genere automatiquement l'implementation du DAO
    abstract fun taskDao(): TaskDao

    // Singleton : on ne cree qu'une seule instance de la base
    companion object {
        // Variable qui garde l'instance unique
        private var INSTANCE: AppDatabase? = null

        // Fonction pour obtenir la base (cree une seule fois)
        fun getDatabase(context: Context): AppDatabase {
            // Si l'instance existe deja, on la retourne directement
            return INSTANCE ?: synchronized(this) {
                // Sinon, on la cree
                val db = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_database" // nom du fichier de la base
                ).build()
                INSTANCE = db
                db
            }
        }
    }
}