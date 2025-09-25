package com.snippy.note.mapper;

import com.snippy.common.interfaces.mapper.base.BaseCreateMapper;
import com.snippy.note.model.Note;
import com.snippy.note.request.CreateNoteRequest;
import com.snippy.note.response.CreateNoteResponse;
import org.springframework.stereotype.Component;

@Component
public class CreateNoteMapper implements BaseCreateMapper<CreateNoteRequest, CreateNoteResponse, Note> {
    @Override
    public Note toEntity(CreateNoteRequest request) {
        return Note.builder()
                .title(request.getTitle())
                .content(request.getContent())
                .build();
    }

    @Override
    public CreateNoteResponse toResponse(Note note) {
        return CreateNoteResponse.builder()
                .noteId(note.getId())
                .build();
    }
}
