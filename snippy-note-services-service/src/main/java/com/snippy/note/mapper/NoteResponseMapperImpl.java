package com.snippy.note.mapper;

import com.snippy.note.interfaces.NoteResponseMapper;
import com.snippy.note.response.*;
import com.snippy.note.model.Note;
import org.springframework.stereotype.Component;

@Component
public class NoteResponseMapperImpl implements NoteResponseMapper {
    
    @Override
    public SaveNoteResponse toSaveNoteResponse(Note note) {
        return SaveNoteResponse
                .builder()
                .id(note.getId())
                .title(note.getTitle())
                .content(note.getContent())
                .build();
    }
    
    @Override
    public GetNoteByIdResponse toGetNoteByIdResponse(Note note) {
        return GetNoteByIdResponse
                .builder()
                .id(note.getId())
                .title(note.getTitle())
                .content(note.getContent())
                .build();
    }
    
    @Override
    public UpdateNoteResponse toUpdateNoteResponse(Note note) {
        return UpdateNoteResponse
                .builder()
                .id(note.getId())
                .title(note.getTitle())
                .content(note.getContent())
                .build();
    }
    
    @Override
    public PartialUpdateResponse toPartialUpdateResponse(Note note) {
        return PartialUpdateResponse
                .builder()
                .id(note.getId())
                .title(note.getTitle())
                .content(note.getContent())
                .build();
    }
    
    @Override
    public DeleteNoteResponse toDeleteNoteResponse(int count) {
        return DeleteNoteResponse
                .builder()
                .count(count)
                .build();
    }
}
