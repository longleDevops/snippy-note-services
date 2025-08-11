package com.snippy.note.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SaveNoteResponse {
    private Long id;
    private String title;
    private String content;

}
