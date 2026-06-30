package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes")
data class NoteEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val content: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "todos")
data class TodoEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val dueDate: String, // YYYY-MM-DD
    val dueTime: String, // HH:mm
    val priority: String, // "Yüksək" (High), "Orta" (Medium), "Aşağı" (Low)
    val isCompleted: Boolean = false,
    val reminderActive: Boolean = false,
    val reminderCount: Int = 1
)

@Entity(tableName = "goals")
data class GoalEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val imageUrl: String, // Local URI or preset identifier
    val isCompleted: Boolean = false,
    val year: Int = 2026
)

@Entity(tableName = "events")
data class EventEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val description: String,
    val eventDate: String, // YYYY-MM-DD
    val eventTime: String, // HH:mm
    val reminderTimeOffset: Int = 15, // minutes before
    val isSynced: Boolean = false
)

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val type: String, // "Gəlir" (Income) or "Xərc" (Expense)
    val amount: Double,
    val category: String, // "Maaş", "Nəqliyyat", "Qida", "Əyləncə", "Digər"
    val description: String,
    val date: String // YYYY-MM-DD
)

@Entity(tableName = "journals")
data class JournalEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val date: String, // YYYY-MM-DD (unique or primary check)
    val entryText: String,
    val photoPath: String? = null,
    val mood: String = "Sakit" // "Şən", "Sakit", "Məyus", "Yorğun"
)
