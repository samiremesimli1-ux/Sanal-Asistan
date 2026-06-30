package com.example.data

import kotlinx.coroutines.flow.Flow

class DataRepository(private val db: AppDatabase) {

    // Notes
    val allNotes: Flow<List<NoteEntity>> = db.noteDao().getAllNotes()
    suspend fun insertNote(note: NoteEntity) = db.noteDao().insertNote(note)
    suspend fun deleteNote(note: NoteEntity) = db.noteDao().deleteNote(note)
    suspend fun deleteNoteById(id: Int) = db.noteDao().deleteNoteById(id)

    // To-dos
    val allTodos: Flow<List<TodoEntity>> = db.todoDao().getAllTodos()
    suspend fun insertTodo(todo: TodoEntity) = db.todoDao().insertTodo(todo)
    suspend fun deleteTodo(todo: TodoEntity) = db.todoDao().deleteTodo(todo)
    suspend fun updateTodoCompletionStatus(id: Int, isCompleted: Boolean) = db.todoDao().updateCompletionStatus(id, isCompleted)
    suspend fun deleteTodoById(id: Int) = db.todoDao().deleteTodoById(id)

    // Goals (Vision Board)
    fun getGoalsByYear(year: Int): Flow<List<GoalEntity>> = db.goalDao().getGoalsByYear(year)
    val availableYears: Flow<List<Int>> = db.goalDao().getAvailableYears()
    suspend fun insertGoal(goal: GoalEntity) = db.goalDao().insertGoal(goal)
    suspend fun deleteGoal(goal: GoalEntity) = db.goalDao().deleteGoal(goal)
    suspend fun updateGoalCompletion(id: Int, isCompleted: Boolean) = db.goalDao().updateGoalCompletion(id, isCompleted)
    suspend fun deleteGoalById(id: Int) = db.goalDao().deleteGoalById(id)

    // Calendar Events
    val allEvents: Flow<List<EventEntity>> = db.eventDao().getAllEvents()
    suspend fun insertEvent(event: EventEntity): Long = db.eventDao().insertEvent(event)
    suspend fun deleteEvent(event: EventEntity) = db.eventDao().deleteEvent(event)
    suspend fun deleteEventById(id: Int) = db.eventDao().deleteEventById(id)

    // Transactions
    val allTransactions: Flow<List<TransactionEntity>> = db.transactionDao().getAllTransactions()
    suspend fun insertTransaction(transaction: TransactionEntity) = db.transactionDao().insertTransaction(transaction)
    suspend fun deleteTransaction(transaction: TransactionEntity) = db.transactionDao().deleteTransaction(transaction)
    suspend fun deleteTransactionById(id: Int) = db.transactionDao().deleteTransactionById(id)

    // Journals
    val allJournals: Flow<List<JournalEntity>> = db.journalDao().getAllJournals()
    suspend fun getJournalByDate(date: String): JournalEntity? = db.journalDao().getJournalByDate(date)
    suspend fun insertJournal(journal: JournalEntity) = db.journalDao().insertJournal(journal)
    suspend fun deleteJournal(journal: JournalEntity) = db.journalDao().deleteJournal(journal)
}
