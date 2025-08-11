package com.snippy.note.resource;

import com.snippy.note.model.Note;
import com.snippy.note.request.DeleteNoteRequest;
import com.snippy.note.request.SaveNoteRequest;
import com.snippy.note.response.DeleteNoteResponse;
import com.snippy.note.response.SaveNoteResponse;
import com.snippy.note.services.NoteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<SaveNoteResponse> saveNote(@RequestBody SaveNoteRequest request) {
        SaveNoteResponse response = noteService.saveNote(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @DeleteMapping("/note")
    public ResponseEntity<DeleteNoteResponse> deleteNote(@RequestBody DeleteNoteRequest request) {
        DeleteNoteResponse response = noteService.deleteNote(request);

        HttpStatus status = response.getCount() == 1
                ? HttpStatus.OK
                : response.getCount() == 0
                    ? HttpStatus.NOT_FOUND
                        : HttpStatus.INTERNAL_SERVER_ERROR;

        return ResponseEntity
                .status(status)
                .body(response);
    }
}
