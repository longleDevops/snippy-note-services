package com.snippy.note.response;

import com.snippy.common.response.BaseResponse;
import com.snippy.note.model.Note;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.List;

/** Service-specific response (no envelope). */
@Getter
@Setter
@SuperBuilder
public class GetAllNotesResponse extends BaseResponse {
    private List<Note> notes;
}
