package com.snippy.note.services;

import com.snippy.note.exceptions.NoteNotFoundException;
import com.snippy.note.mapper.GetNoteMapper;
import com.snippy.note.model.Note;
import com.snippy.note.repositories.NoteRepository;
import com.snippy.note.response.GetNoteResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class GetNoteService {

    private final NoteRepository noteRepository;
    private final GetNoteMapper getNoteMapper;

    public GetNoteResponse getNoteById(Long id, String userId) {
        log.info("Getting note with id: {} for user: {}", id, userId);
        
        Note note = noteRepository.findActiveNoteByIdAndUserId(id, userId)
                .orElseThrow(() -> NoteNotFoundException.forIdAndUser(id, userId));
        
        log.info("Successfully retrieved note with id: {} for user: {}", id, userId);
        return getNoteMapper.toResponse(note);
    }

    public List<GetNoteResponse> getAllNotes(String userId) {
        log.info("Getting all notes for user: {}", userId);
        
        List<Note> notes = noteRepository.findActiveNotesByUserId(userId);
        
        log.info("Successfully retrieved {} notes for user: {}", notes.size(), userId);
        return notes.stream()
                .map(getNoteMapper::toResponse)
                .collect(Collectors.toList());
    }

    public Page<GetNoteResponse> getNotesWithPagination(String userId, int page, int size, String sortBy, String sortDirection) {
        log.info("Getting notes with pagination for user: {}, page: {}, size: {}", userId, page, size);
        
        Sort sort = Sort.by(Sort.Direction.fromString(sortDirection), sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);
        
        Page<Note> notesPage = noteRepository.findActiveNotesByUserId(userId, pageable);
        
        log.info("Successfully retrieved {} notes (page {}/{}) for user: {}", 
                notesPage.getNumberOfElements(), page + 1, notesPage.getTotalPages(), userId);
        
        return notesPage.map(getNoteMapper::toResponse);
    }

    public List<GetNoteResponse> searchNotes(String userId, String searchTerm) {
        log.info("Searching notes for user: {} with term: {}", userId, searchTerm);
        
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return getAllNotes(userId);
        }
        
        List<Note> notes = noteRepository.searchActiveNotesByUserId(userId, searchTerm.trim());
        
        log.info("Found {} notes matching search term '{}' for user: {}", notes.size(), searchTerm, userId);
        return notes.stream()
                .map(getNoteMapper::toResponse)
                .collect(Collectors.toList());
    }

    public Page<GetNoteResponse> searchNotesWithPagination(String userId, String searchTerm, int page, int size, String sortBy, String sortDirection) {
        log.info("Searching notes with pagination for user: {} with term: {}, page: {}, size: {}", userId, searchTerm, page, size);
        
        Sort sort = Sort.by(Sort.Direction.fromString(sortDirection), sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);
        
        Page<Note> notesPage;
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            notesPage = noteRepository.findActiveNotesByUserId(userId, pageable);
        } else {
            notesPage = noteRepository.searchActiveNotesByUserId(userId, searchTerm.trim(), pageable);
        }
        
        log.info("Found {} notes matching search term '{}' (page {}/{}) for user: {}", 
                notesPage.getNumberOfElements(), searchTerm, page + 1, notesPage.getTotalPages(), userId);
        
        return notesPage.map(getNoteMapper::toResponse);
    }

    public long getNoteCount(String userId) {
        log.info("Getting note count for user: {}", userId);
        
        long count = noteRepository.countActiveNotesByUserId(userId);
        
        log.info("User {} has {} active notes", userId, count);
        return count;
    }

    public boolean noteExists(Long id, String userId) {
        return noteRepository.existsActiveNoteByIdAndUserId(id, userId);
    }
}