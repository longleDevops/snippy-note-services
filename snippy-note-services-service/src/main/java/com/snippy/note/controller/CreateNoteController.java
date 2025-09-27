package com.snippy.note.controller;

import com.snippy.common.interfaces.controller.BaseCreateController;
import com.snippy.common.response.ApiResponse;
import com.snippy.common.util.ResponseBuilder;
import com.snippy.note.request.CreateNoteRequest;
import com.snippy.note.response.CreateNoteResponse;
import com.snippy.note.services.CreateNoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/notes")
@RequiredArgsConstructor
public class CreateNoteController implements BaseCreateController<CreateNoteRequest, CreateNoteResponse> {

    private final CreateNoteService service;

    @Override
    @PostMapping
    public ResponseEntity<ApiResponse<CreateNoteResponse>> sync(@RequestBody CreateNoteRequest request) {
        return ResponseBuilder.created(service.execute(request));
    }
}
