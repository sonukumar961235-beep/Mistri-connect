package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "workers")
data class WorkerEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val category: String,
    val rating: Double,
    val wage: String,
    val distance: String,
    val isFeatured: Boolean = false,
    val isAvailable: Boolean = true
)
