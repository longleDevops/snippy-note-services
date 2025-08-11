package com.snippy.note.resource;


import com.snippy.note.dto.NoteRequest;
import com.snippy.note.model.Note;
import com.snippy.note.services.NoteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class NoteResource {

    private final NoteService noteService;

    public NoteResource(NoteService noteService) {
        this.noteService = noteService;
    }

    @GetMapping("/notes")
    public List<Note> getNotes() {
        return noteService.getAllNotes();
    }

    @PostMapping("/note")
    public Note createNote(@RequestBody NoteRequest request) {
        return noteService.saveNote(request);
    }
}
