package com.snippy.note.services;

import com.snippy.note.interfaces.NoteService;
import com.snippy.note.interfaces.NoteResponseMapper;
import com.snippy.note.request.PartialUpdateRequest;
import com.snippy.note.request.SaveNoteRequest;
import com.snippy.note.request.UpdateNoteRequest;
import com.snippy.note.response.*;
import com.snippy.note.model.Note;
import com.snippy.note.repositories.NoteRepository;
import com.snippy.note.exceptions.NoteNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class NoteServiceImpl implements NoteService {

    private final NoteRepository noteRepository;
    private final NoteResponseMapper responseMapper;

    public NoteServiceImpl(NoteRepository noteRepository, NoteResponseMapper responseMapper) {
        this.noteRepository = noteRepository;
        this.responseMapper = responseMapper;
    }

    @Override
    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }

    @Override
    public SaveNoteResponse saveNote(SaveNoteRequest request) {
        Note note = Note
                .builder()
                .title(request.getTitle())
                .content(request.getContent())
                .build();

        Note savedNote = noteRepository.save(note);
        return responseMapper.toSaveNoteResponse(savedNote);
    }

    @Override
    public DeleteNoteResponse deleteNote(Long id) {
        int rows = noteRepository.deleteNoteByIdReturnCount(id);
        return responseMapper.toDeleteNoteResponse(rows);
    }

    @Override
    public GetNoteByIdResponse getNoteById(Long id) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new NoteNotFoundException("Note not found with id: " + id));
        
        return responseMapper.toGetNoteByIdResponse(note);
    }

    @Override
    public UpdateNoteResponse updateNote(Long id, UpdateNoteRequest request) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new NoteNotFoundException("Note not found with id: " + id));
        
        note.setTitle(request.getTitle());
        note.setContent(request.getContent());

        Note updatedNote = noteRepository.save(note);
        return responseMapper.toUpdateNoteResponse(updatedNote);
    }

    @Override
    public PartialUpdateResponse partialUpdateNote(Long id, PartialUpdateRequest request) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new NoteNotFoundException("Note not found with id: " + id));
        
        if (request.getTitle() != null) {
            note.setTitle(request.getTitle());
        }
        if (request.getContent() != null) {
            note.setContent(request.getContent());
        }

        Note savedNote = noteRepository.save(note);
        return responseMapper.toPartialUpdateResponse(savedNote);
    }
}
