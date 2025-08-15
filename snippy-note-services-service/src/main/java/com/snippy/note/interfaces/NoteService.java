package com.snippy.note.interfaces;

import com.snippy.note.request.PartialUpdateRequest;
import com.snippy.note.request.SaveNoteRequest;
import com.snippy.note.request.UpdateNoteRequest;
import com.snippy.note.response.*;
import com.snippy.note.model.Note;

import java.util.List;

/**
 * Service interface for note operations following Interface Segregation Principle.
 * Defines the contract for note-related business operations.
 */
public interface NoteService {

    List<Note> getAllNotes();

    SaveNoteResponse saveNote(SaveNoteRequest request);

    DeleteNoteResponse deleteNote(Long id);

    GetNoteByIdResponse getNoteById(Long id);

    UpdateNoteResponse updateNote(Long id, UpdateNoteRequest request);

    PartialUpdateResponse partialUpdateNote(Long id, PartialUpdateRequest request);
}
