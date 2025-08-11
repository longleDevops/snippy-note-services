package com.snippy.note.services;

import com.snippy.note.request.DeleteNoteRequest;
import com.snippy.note.request.SaveNoteRequest;
import com.snippy.note.response.DeleteNoteResponse;
import com.snippy.note.response.SaveNoteResponse;
import com.snippy.note.model.Note;
import com.snippy.note.repositories.NoteRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteService {

    private final NoteRepository noteRepository;

    public NoteService(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }

    public SaveNoteResponse saveNote(SaveNoteRequest request) {
        Note note = Note
                .builder()
                .title(request.getTitle())
                .content(request.getContent())
                .build();

        Note response = noteRepository.save(note);
        return SaveNoteResponse
                .builder()
                .id(response.getId())
                .title(response.getTitle())
                .content(response.getContent())
                .build();
    }

    public DeleteNoteResponse deleteNote(DeleteNoteRequest request) {
        int rows = noteRepository.deleteNoteByIdReturnCount(request.getId());
        return DeleteNoteResponse
                .builder()
                .count(rows)
                .build();
    }
}
