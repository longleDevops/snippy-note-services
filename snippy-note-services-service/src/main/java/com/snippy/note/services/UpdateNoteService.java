package com.snippy.note.services;

import com.snippy.common.impl.BasePutServiceImpl;
import com.snippy.note.mapper.UpdateNoteMapper;
import com.snippy.note.model.Note;
import com.snippy.note.repositories.NoteRepository;
import com.snippy.note.request.UpdateNoteRequest;
import com.snippy.note.response.UpdateNoteResponse;
import org.springframework.stereotype.Service;

@Service
public class UpdateNoteService extends BasePutServiceImpl<Note, UpdateNoteRequest, UpdateNoteResponse, Long> {

    public UpdateNoteService(NoteRepository repository, UpdateNoteMapper mapper) {
        super(repository, mapper);
    }

}
