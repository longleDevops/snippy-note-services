package com.snippy.note.interfaces;

import com.snippy.note.response.*;
import com.snippy.note.model.Note;

/**
 * Interface for mapping Note entities to response DTOs.
 * Follows Single Responsibility Principle by handling only response mapping.
 */
public interface NoteResponseMapper {

    SaveNoteResponse toSaveNoteResponse(Note note);

    GetNoteByIdResponse toGetNoteByIdResponse(Note note);

    UpdateNoteResponse toUpdateNoteResponse(Note note);

    PartialUpdateResponse toPartialUpdateResponse(Note note);

    DeleteNoteResponse toDeleteNoteResponse(int count);
}
