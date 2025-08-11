package com.snippy.note.services;

import com.snippy.note.request.PartialUpdateRequest;
import com.snippy.note.request.SaveNoteRequest;
import com.snippy.note.request.UpdateNoteRequest;
import com.snippy.note.response.*;
import com.snippy.note.model.Note;
import com.snippy.note.repositories.NoteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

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

    public DeleteNoteResponse deleteNote(Long id) {
        int rows = noteRepository.deleteNoteByIdReturnCount(id);
        return DeleteNoteResponse
                .builder()
                .count(rows)
                .build();
    }

    public GetNoteByIdResponse getNoteById(Long id) {
        Optional<Note> response = noteRepository.findById(id);
        if (response.isEmpty()) {
            // Handle not found case — could throw exception or return null or custom response
            return null; // or throw new NotFoundException("Note not found");
        }
        Note note = response.get();

        return GetNoteByIdResponse
                .builder()
                .id(note.getId())
                .title(note.getTitle())
                .content(note.getContent())
                .build();
    }

    public UpdateNoteResponse updateNote(Long id, UpdateNoteRequest request) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Note not found"));
        note.setTitle(request.getTitle());
        note.setContent(request.getContent());

        Note response = noteRepository.save(note);

        return UpdateNoteResponse
                .builder()
                .id(response.getId())
                .title(response.getTitle())
                .content(response.getContent())
                .build();
    }

    public PartialUpdateResponse partialUpdateNote(Long id, PartialUpdateRequest request) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Note not found"));
        if (request.getTitle() != null) {
            note.setTitle(request.getTitle());
        }
        if (request.getContent() != null) {
            note.setContent(request.getContent());
        }
        // Example: if you later add tags or other fields
        // if (request.getTags() != null) {
        //     note.setTags(request.getTags());
        // }

        Note saved = noteRepository.save(note);

        return PartialUpdateResponse.builder()
                .id(saved.getId())
                .title(saved.getTitle())
                .content(saved.getContent())
                .build();
    }
}
