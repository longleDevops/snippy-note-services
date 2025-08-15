package com.snippy.note.mapper;

import com.snippy.note.interfaces.NoteService;
import com.snippy.note.interfaces.NoteServiceFactory;
import com.snippy.note.interfaces.NoteResponseMapper;
import com.snippy.note.repositories.NoteRepository;
import com.snippy.note.services.NoteServiceImpl;
import com.snippy.note.services.ServiceConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class NoteServiceFactoryImpl implements NoteServiceFactory {
    
    private final NoteRepository noteRepository;
    private final NoteResponseMapper responseMapper;
    
    @Autowired
    public NoteServiceFactoryImpl(NoteRepository noteRepository, NoteResponseMapper responseMapper) {
        this.noteRepository = noteRepository;
        this.responseMapper = responseMapper;
    }
    
    @Override
    public NoteService createNoteService() {
        return new NoteServiceImpl(noteRepository, responseMapper);
    }
    
    @Override
    public NoteService createNoteService(ServiceConfig config) {
        // Here you could create different service implementations based on config
        // For example, a cached service, validated service, etc.
        if (config.isEnableCaching()) {
            // Could return a CachedNoteService implementation
            return new NoteServiceImpl(noteRepository, responseMapper);
        }
        
        if (config.isEnableValidation()) {
            // Could return a ValidatedNoteService implementation
            return new NoteServiceImpl(noteRepository, responseMapper);
        }
        
        // Default implementation
        return new NoteServiceImpl(noteRepository, responseMapper);
    }
}
