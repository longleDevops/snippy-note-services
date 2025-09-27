package com.snippy.note.controller;

import com.snippy.common.interfaces.controller.BaseDeleteController;
import com.snippy.common.response.ApiResponse;
import com.snippy.common.util.ResponseBuilder;
import com.snippy.note.response.DeleteNoteResponse;
import com.snippy.note.services.DeleteNoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/notes")
@RequiredArgsConstructor
public class DeleteNoteController implements BaseDeleteController<Long, DeleteNoteResponse> {

    private final DeleteNoteService service;

    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<DeleteNoteResponse>> sync(@PathVariable Long id) {
        return ResponseBuilder.ok(service.execute(id));
    }

}
