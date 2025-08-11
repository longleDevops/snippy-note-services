package com.snippy.note.request;

import lombok.Data;

@Data
public class PartialUpdateRequest {
    private String title;
    private String content;
}
