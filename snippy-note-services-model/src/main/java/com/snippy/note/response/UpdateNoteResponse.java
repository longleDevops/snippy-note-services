package com.snippy.note.response;

import com.snippy.common.response.BaseResponse;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class UpdateNoteResponse extends BaseResponse {
    private Long id;
    private String title;
    private String content;
}
