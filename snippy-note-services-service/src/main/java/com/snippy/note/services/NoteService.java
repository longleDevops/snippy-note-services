package com.snippy.note.services;

import com.snippy.note.dto.NoteRequest;
import com.snippy.note.model.Note;
import com.snippy.note.repositories.NoteRepository;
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

    public Note saveNote(NoteRequest request) {
        Note note = Note
                .builder()
                .title(request.getTitle())
                .content(request.getContent())
                .build();

        return noteRepository.save(note);
    }
}
