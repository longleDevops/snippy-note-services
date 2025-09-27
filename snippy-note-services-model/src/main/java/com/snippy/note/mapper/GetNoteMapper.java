package com.snippy.note.mapper;

import com.snippy.common.interfaces.mapper.base.BaseGetMapper;
import com.snippy.note.model.Note;
import com.snippy.note.response.GetNoteResponse;
import org.springframework.stereotype.Component;

@Component
public class GetNoteMapper implements BaseGetMapper<GetNoteResponse, Note> {


    @Override
    public GetNoteResponse toResponse(Note note) {
        return GetNoteResponse.builder()
                .id(note.getId())
                .title(note.getTitle())
                .content(note.getContent())
                .build();
    }
}
