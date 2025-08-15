package com.snippy.note.controller;

import com.snippy.note.interfaces.BaseController;
import com.snippy.note.util.ApiResponse;
import com.snippy.note.model.Note;
import com.snippy.note.request.PartialUpdateRequest;
import com.snippy.note.request.SaveNoteRequest;
import com.snippy.note.request.UpdateNoteRequest;
import com.snippy.note.response.*;
import com.snippy.note.interfaces.NoteService;
import com.snippy.note.util.ResponseBuilder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/notes")
@RequiredArgsConstructor
@Slf4j
public class NoteController implements BaseController<Note, Long, SaveNoteRequest, UpdateNoteRequest, PartialUpdateRequest> {

    private final NoteService noteService;

    @Override
    @GetMapping
    public ResponseEntity<ApiResponse<Object>> getAll() {
        log.info("Fetching all notes");
        try {
            List<Note> notes = noteService.getAllNotes();
            log.info("Successfully retrieved {} notes", notes.size());
            return ResponseBuilder.success(notes, "Notes retrieved successfully");
        } catch (Exception e) {
            log.error("Error fetching notes", e);
            return ResponseBuilder.internalServerError("Failed to retrieve notes");
        }
    }

    @Override
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> getById(@PathVariable Long id) {
        log.info("Fetching note with ID: {}", id);
        
        try {
            GetNoteByIdResponse response = noteService.getNoteById(id);
            log.info("Successfully retrieved note with ID: {}", id);
            return ResponseBuilder.success(response, "Note retrieved successfully");
        } catch (Exception e) {
            log.error("Error fetching note with ID: {}", id, e);
            return ResponseBuilder.internalServerError("Failed to retrieve note");
        }
    }

    @Override
    @PostMapping
    public ResponseEntity<ApiResponse<Object>> create(@RequestBody SaveNoteRequest request) {
        log.info("Creating new note with title: {}", request.getTitle());
        
        try {
            SaveNoteResponse response = noteService.saveNote(request);
            log.info("Successfully created note with ID: {}", response.getId());
            return ResponseBuilder.created(response);
        } catch (Exception e) {
            log.error("Error creating note", e);
            return ResponseBuilder.internalServerError("Failed to create note");
        }
    }

    @Override
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> update(@PathVariable Long id, @RequestBody UpdateNoteRequest request) {
        log.info("Updating note with ID: {}", id);
        
        try {
            UpdateNoteResponse response = noteService.updateNote(id, request);
            log.info("Successfully updated note with ID: {}", id);
            return ResponseBuilder.success(response, "Note updated successfully");
        } catch (Exception e) {
            log.error("Error updating note with ID: {}", id, e);
            return ResponseBuilder.internalServerError("Failed to update note");
        }
    }

    @Override
    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> partialUpdate(@PathVariable Long id, @RequestBody PartialUpdateRequest request) {
        log.info("Partially updating note with ID: {}", id);
        
        try {
            PartialUpdateResponse response = noteService.partialUpdateNote(id, request);
            log.info("Successfully partially updated note with ID: {}", id);
            return ResponseBuilder.success(response, "Note updated successfully");
        } catch (Exception e) {
            log.error("Error partially updating note with ID: {}", id, e);
            return ResponseBuilder.internalServerError("Failed to update note");
        }
    }

    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id) {
        log.info("Deleting note with ID: {}", id);
        
        try {
            DeleteNoteResponse response = noteService.deleteNote(id);
            
            if (response.getCount() == 1) {
                log.info("Successfully deleted note with ID: {}", id);
                return ResponseBuilder.success("Note deleted successfully");
            } else if (response.getCount() == 0) {
                log.warn("Note not found for deletion with ID: {}", id);
                return ResponseBuilder.notFound("Note not found");
            } else {
                log.error("Unexpected deletion count: {} for note ID: {}", response.getCount(), id);
                return ResponseBuilder.internalServerError("Unexpected deletion result");
            }
        } catch (Exception e) {
            log.error("Error deleting note with ID: {}", id, e);
            return ResponseBuilder.internalServerError("Failed to delete note");
        }
    }
}
