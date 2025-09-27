package com.snippy.note.request;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.snippy.common.request.BaseRequest;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class CreateNoteRequest extends BaseRequest {

    private String title;

    private String content;

}
