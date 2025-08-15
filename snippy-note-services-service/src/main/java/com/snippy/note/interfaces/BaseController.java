package com.snippy.note.interfaces;

import com.snippy.note.util.ApiResponse;
import org.springframework.http.ResponseEntity;

public interface BaseController<T, ID, CreateRequest, UpdateRequest, PartialUpdateRequest> {
    
    ResponseEntity<ApiResponse<Object>> getAll();
    
    ResponseEntity<ApiResponse<Object>> getById(ID id);
    
    ResponseEntity<ApiResponse<Object>> create(CreateRequest request);
    
    ResponseEntity<ApiResponse<Object>> update(ID id, UpdateRequest request);
    
    ResponseEntity<ApiResponse<Object>> partialUpdate(ID id, PartialUpdateRequest request);
    
    ResponseEntity<ApiResponse<String>> delete(ID id);
}
