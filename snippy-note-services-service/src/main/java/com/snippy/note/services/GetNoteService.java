package com.snippy.note.services;

import com.snippy.common.impl.BaseGetServiceImpl;
import com.snippy.note.mapper.GetNoteMapper;
import com.snippy.note.model.Note;
import com.snippy.note.repositories.NoteRepository;
import com.snippy.note.response.GetNoteResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class GetNoteService extends BaseGetServiceImpl<Note, GetNoteResponse, Long> {

    public GetNoteService(NoteRepository repository, GetNoteMapper mapper) {
        super(repository, mapper);
    }
}