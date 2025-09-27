package com.snippy.note.response;

import com.snippy.common.response.BaseResponse;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class GetNoteResponse extends BaseResponse {
    private Long id;
    private String title;
    private String content;
}
