package com.snippy.note.controller;

import com.snippy.common.interfaces.controller.BaseGetAllController;
import com.snippy.common.interfaces.controller.BaseGetController;
import com.snippy.common.response.ApiResponse;
import com.snippy.common.util.ResponseBuilder;
import com.snippy.note.response.GetAllNoteResponse;
import com.snippy.note.response.GetNoteResponse;
import com.snippy.note.services.GetAllNoteService;
import com.snippy.note.services.GetNoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/notes")
@RequiredArgsConstructor
public class GetAllNoteController implements BaseGetAllController<GetAllNoteResponse> {

    private final GetAllNoteService service;

    @Override
    @GetMapping
    public ResponseEntity<ApiResponse<GetAllNoteResponse>> sync() {
        return ResponseBuilder.ok(service.execute());
    }

}
