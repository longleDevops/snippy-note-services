package com.snippy.note.mapper;

import com.snippy.common.interfaces.mapper.base.BasePutMapper;
import com.snippy.note.model.Note;
import com.snippy.note.request.UpdateNoteRequest;
import com.snippy.note.response.UpdateNoteResponse;
import org.springframework.stereotype.Component;

@Component
public class UpdateNoteMapper implements BasePutMapper<UpdateNoteRequest, UpdateNoteResponse, Note> {

    @Override
    public UpdateNoteResponse toResponse(Note note) {
        return UpdateNoteResponse.builder()
                .title(note.getTitle())
                .id(note.getId())
                .content(note.getContent())
                .build();
    }

    @Override
    public void applyUpdates(Note note, UpdateNoteRequest request) {
        note.setContent(request.getContent());
        note.setTitle(request.getTitle());
    }
}
