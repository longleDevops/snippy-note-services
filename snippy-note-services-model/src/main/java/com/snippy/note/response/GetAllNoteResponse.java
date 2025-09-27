package com.snippy.note.response;

import com.snippy.common.response.BaseResponse;
import com.snippy.note.model.Note;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class GetAllNoteResponse extends BaseResponse {
    private List<Note> notes;
}
