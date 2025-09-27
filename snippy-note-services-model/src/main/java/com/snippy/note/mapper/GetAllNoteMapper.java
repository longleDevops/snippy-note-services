package com.snippy.note.mapper;

import com.snippy.common.interfaces.mapper.base.BaseGetAllMapper;
import com.snippy.note.model.Note;
import com.snippy.note.response.GetAllNoteResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GetAllNoteMapper implements BaseGetAllMapper<GetAllNoteResponse, Note> {

    @Override
    public GetAllNoteResponse toResponse(List<Note> list) {
        return GetAllNoteResponse.builder()
                .notes(List.copyOf(list))
                .build();
    }

}
