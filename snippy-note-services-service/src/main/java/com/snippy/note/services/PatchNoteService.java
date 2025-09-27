package com.snippy.note.services;

import com.snippy.common.impl.BasePatchServiceImpl;
import com.snippy.note.mapper.PatchNoteMapper;
import com.snippy.note.model.Note;
import com.snippy.note.repositories.NoteRepository;
import com.snippy.note.request.PatchNoteRequest;
import com.snippy.note.response.PatchNoteResponse;
import org.springframework.stereotype.Service;

@Service
public class PatchNoteService extends BasePatchServiceImpl<Note, PatchNoteRequest, PatchNoteResponse, Long> {

    public PatchNoteService(NoteRepository repository, PatchNoteMapper mapper) {
        super(repository, mapper);
    }

}
