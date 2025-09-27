package com.snippy.note.response;

import com.snippy.common.response.BaseResponse;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class DeleteNoteResponse extends BaseResponse {
    private String message;
}
