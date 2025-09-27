package com.snippy.note.controller;

import com.snippy.common.interfaces.controller.BasePutController;
import com.snippy.common.response.ApiResponse;
import com.snippy.common.util.ResponseBuilder;
import com.snippy.note.request.UpdateNoteRequest;
import com.snippy.note.response.UpdateNoteResponse;
import com.snippy.note.services.UpdateNoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/notes")
@RequiredArgsConstructor
public class UpdateNoteController implements BasePutController<Long, UpdateNoteRequest, UpdateNoteResponse> {

    private final UpdateNoteService service;

    @Override
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UpdateNoteResponse>> sync(@PathVariable Long id, @RequestBody UpdateNoteRequest request) {
        return ResponseBuilder.ok(service.execute(id, request));
    }
}
