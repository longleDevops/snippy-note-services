package com.snippy.note.services;

import com.snippy.note.exceptions.NoteNotFoundException;
import com.snippy.note.exceptions.NoteValidationException;
import com.snippy.note.mapper.UpdateNoteMapper;
import com.snippy.note.model.Note;
import com.snippy.note.repositories.NoteRepository;
import com.snippy.note.request.UpdateNoteRequest;
import com.snippy.note.response.UpdateNoteResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.validation.ConstraintViolation;
import javax.validation.Validator;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class UpdateNoteService {

    private final NoteRepository noteRepository;
    private final UpdateNoteMapper updateNoteMapper;
    private final Validator validator;

    public UpdateNoteResponse updateNote(Long id, UpdateNoteRequest request, String userId) {
        log.info("Updating note with id: {} for user: {}", id, userId);
        
        // Validate request
        validateRequest(request);
        
        // Sanitize input
        request.sanitize();
        
        // Find existing note
        Note existingNote = noteRepository.findActiveNoteByIdAndUserId(id, userId)
                .orElseThrow(() -> NoteNotFoundException.forIdAndUser(id, userId));
        
        // Update note fields
        existingNote.setTitle(request.getTitle());
        existingNote.setContent(request.getContent());
        
        // Save updated note
        Note updatedNote = noteRepository.save(existingNote);
        log.info("Successfully updated note with id: {} for user: {}", id, userId);
        
        // Map to response
        return updateNoteMapper.toResponse(updatedNote);
    }

    public UpdateNoteResponse partialUpdateNote(Long id, UpdateNoteRequest request, String userId) {
        log.info("Partially updating note with id: {} for user: {}", id, userId);
        
        // Find existing note
        Note existingNote = noteRepository.findActiveNoteByIdAndUserId(id, userId)
                .orElseThrow(() -> NoteNotFoundException.forIdAndUser(id, userId));
        
        // Update only provided fields
        if (request.getTitle() != null && !request.getTitle().trim().isEmpty()) {
            existingNote.setTitle(request.getTitle().trim());
        }
        if (request.getContent() != null && !request.getContent().trim().isEmpty()) {
            existingNote.setContent(request.getContent().trim());
        }
        
        // Save updated note
        Note updatedNote = noteRepository.save(existingNote);
        log.info("Successfully partially updated note with id: {} for user: {}", id, userId);
        
        // Map to response
        return updateNoteMapper.toResponse(updatedNote);
    }
    
    private void validateRequest(UpdateNoteRequest request) {
        if (request == null) {
            throw new NoteValidationException("Request cannot be null");
        }
        
        // Validate using Bean Validation
        Set<ConstraintViolation<UpdateNoteRequest>> violations = validator.validate(request);
        if (!violations.isEmpty()) {
            String errorMessage = violations.stream()
                    .map(ConstraintViolation::getMessage)
                    .collect(Collectors.joining(", "));
            throw new NoteValidationException("Validation failed: " + errorMessage);
        }
        
        // Additional business validation
        if (!request.isValid()) {
            throw new NoteValidationException("Invalid request data");
        }
    }
}