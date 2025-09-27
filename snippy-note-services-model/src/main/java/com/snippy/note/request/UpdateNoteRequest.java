package com.snippy.note.request;

import com.snippy.common.request.BaseRequest;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class UpdateNoteRequest extends BaseRequest {
    private String title;
    private String content;
}
