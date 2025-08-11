package com.snippy.note.controller;

import com.snippy.note.model.Note;
import com.snippy.note.request.PartialUpdateRequest;
import com.snippy.note.request.SaveNoteRequest;
import com.snippy.note.request.UpdateNoteRequest;
import com.snippy.note.response.*;
import com.snippy.note.services.NoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class NoteController {

    private final NoteService noteService;

    @GetMapping("/notes")
    public List<Note> getAllNotes() {
        return noteService.getAllNotes();
    }

    @GetMapping("/note/{id}")
    public ResponseEntity<GetNoteByIdResponse> getNoteById(@PathVariable Long id) {
        GetNoteByIdResponse response = noteService.getNoteById(id);
        return ResponseEntity
                .ok(response);
    }

    @PostMapping("/note")
    public ResponseEntity<SaveNoteResponse> saveNote(@RequestBody SaveNoteRequest request) {
        SaveNoteResponse response = noteService.saveNote(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @DeleteMapping("/note/{id}")
    public ResponseEntity<DeleteNoteResponse> deleteNote(@PathVariable Long id) {
        DeleteNoteResponse response = noteService.deleteNote(id);

        HttpStatus status = response.getCount() == 1
                ? HttpStatus.OK
                : response.getCount() == 0
                    ? HttpStatus.NOT_FOUND
                        : HttpStatus.INTERNAL_SERVER_ERROR;

        return ResponseEntity
                .status(status)
                .body(response);
    }

    @PutMapping("/note/{id}")
    public ResponseEntity<UpdateNoteResponse> updateNote(@PathVariable Long id, @RequestBody UpdateNoteRequest request) {
        UpdateNoteResponse response = noteService.updateNote(id, request);
        return  ResponseEntity
                .ok(response);
    }

    @PatchMapping("/note/{id}")
    public ResponseEntity<PartialUpdateResponse> partialUpdateNote(@PathVariable Long id, @RequestBody PartialUpdateRequest request) {
        PartialUpdateResponse response = noteService.partialUpdateNote(id, request);
        return  ResponseEntity
                .ok(response);
    }
}
