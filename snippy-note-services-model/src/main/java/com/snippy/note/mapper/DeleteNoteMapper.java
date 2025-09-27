package com.snippy.note.mapper;

import com.snippy.common.interfaces.mapper.base.BaseDeleteMapper;
import com.snippy.note.response.DeleteNoteResponse;
import org.springframework.stereotype.Component;

@Component
public class DeleteNoteMapper implements BaseDeleteMapper<DeleteNoteResponse> {
    @Override
    public DeleteNoteResponse toResponse() {
        return DeleteNoteResponse.builder()
                .message("Deleted successfully.")
                .build();
    }
}
