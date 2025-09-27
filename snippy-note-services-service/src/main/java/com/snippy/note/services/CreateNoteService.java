package com.snippy.note.services;

import com.snippy.common.impl.BaseCreateServiceImpl;
import com.snippy.note.mapper.CreateNoteMapper;
import com.snippy.note.model.Note;
import com.snippy.note.repositories.NoteRepository;
import com.snippy.note.request.CreateNoteRequest;
import com.snippy.note.response.CreateNoteResponse;
import org.springframework.stereotype.Service;

@Service
public class CreateNoteService extends BaseCreateServiceImpl<Note, CreateNoteRequest, CreateNoteResponse, Long> {

    public CreateNoteService(NoteRepository repository, CreateNoteMapper mapper) {
        super(repository, mapper);
    }

}
