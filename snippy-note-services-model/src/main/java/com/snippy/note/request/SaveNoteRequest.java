package com.snippy.note.request;

import lombok.Data;

@Data
public class SaveNoteRequest {
    private String title;
    private String content;
}
