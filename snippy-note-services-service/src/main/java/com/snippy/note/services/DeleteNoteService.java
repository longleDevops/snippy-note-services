package com.snippy.note.services;

import com.snippy.common.impl.BaseDeleteServiceImpl;
import com.snippy.note.mapper.DeleteNoteMapper;
import com.snippy.note.model.Note;
import com.snippy.note.repositories.NoteRepository;
import com.snippy.note.response.DeleteNoteResponse;
import org.springframework.stereotype.Service;

@Service
public class DeleteNoteService extends BaseDeleteServiceImpl<Note, DeleteNoteResponse, Long> {

    public DeleteNoteService(NoteRepository repository, DeleteNoteMapper mapper) {
        super(repository, mapper);
    }

}
