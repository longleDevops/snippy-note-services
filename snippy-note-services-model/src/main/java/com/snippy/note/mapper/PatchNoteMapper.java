package com.snippy.note.mapper;

import com.snippy.common.interfaces.mapper.base.BasePatchMapper;
import com.snippy.note.model.Note;
import com.snippy.note.request.PatchNoteRequest;
import com.snippy.note.response.PatchNoteResponse;
import org.springframework.stereotype.Component;

@Component
public class PatchNoteMapper implements BasePatchMapper<PatchNoteRequest, PatchNoteResponse, Note> {

    @Override
    public PatchNoteResponse toResponse(Note note) {
        return PatchNoteResponse.builder()
                .id(note.getId())
                .title(note.getTitle())
                .content(note.getContent())
                .build();
    }

    @Override
    public void applyPartialUpdates(Note note, PatchNoteRequest request) {
        if (request.getContent() != null) {
            note.setContent(request.getContent());
        }
        if (request.getTitle() != null) {
            note.setTitle(request.getTitle());
        }
    }
}
