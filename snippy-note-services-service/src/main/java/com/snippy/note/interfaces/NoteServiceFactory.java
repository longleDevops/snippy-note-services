package com.snippy.note.interfaces;

import com.snippy.note.services.ServiceConfig;

public interface NoteServiceFactory {

    NoteService createNoteService();

    NoteService createNoteService(ServiceConfig config);
}
