package com.example.notesapp

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class NotesViewModel : ViewModel() {
    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes: StateFlow<List<Note>> = _notes

    private var nextId = 0L

    fun addNote(title: String) {
        val trimmed = title.trim()
        if (trimmed.isEmpty()) return
        val newNote = Note(id = nextId++, title = trimmed)
        _notes.update { it + newNote }
    }

    fun deleteNote(note: Note) {
        _notes.update { list -> list.filterNot { it.id == note.id } }
    }

    fun updateNote(note: Note) {
        _notes.update { list ->
            list.map { if (it.id == note.id) note else it }
        }
    }
}
