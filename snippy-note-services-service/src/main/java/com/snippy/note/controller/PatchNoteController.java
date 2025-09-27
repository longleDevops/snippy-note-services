package com.snippy.note.controller;

import com.snippy.common.interfaces.controller.BasePatchController;
import com.snippy.common.response.ApiResponse;
import com.snippy.common.util.ResponseBuilder;
import com.snippy.note.request.PatchNoteRequest;
import com.snippy.note.response.PatchNoteResponse;
import com.snippy.note.services.PatchNoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/notes")
@RequiredArgsConstructor
public class PatchNoteController implements BasePatchController<Long, PatchNoteRequest, PatchNoteResponse> {

    private final PatchNoteService service;

    @Override
    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<PatchNoteResponse>> sync(@PathVariable Long id, @RequestBody PatchNoteRequest request) {
        return ResponseBuilder.ok(service.execute(id, request));
    }

}
