package com.snippy.note.services;

import com.snippy.common.impl.BaseGetAllServiceImpl;
import com.snippy.note.mapper.GetAllNoteMapper;
import com.snippy.note.model.Note;
import com.snippy.note.repositories.NoteRepository;
import com.snippy.note.response.GetAllNoteResponse;
import org.springframework.stereotype.Service;

@Service
public class GetAllNoteService extends BaseGetAllServiceImpl<Note, GetAllNoteResponse, Long> {

    public GetAllNoteService(NoteRepository repository, GetAllNoteMapper mapper) {
        super(repository, mapper);
    }

}
