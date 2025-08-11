package com.snippy.note.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DeleteNoteResponse {
    private int count;
}
