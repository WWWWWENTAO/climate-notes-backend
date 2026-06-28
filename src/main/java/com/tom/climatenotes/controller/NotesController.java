package com.tom.climatenotes.controller;

import com.tom.climatenotes.dto.NoteResponse;
import com.tom.climatenotes.service.NoteService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class NotesController {

    private final NoteService noteService;

    public NotesController(NoteService noteService) {
        this.noteService = noteService;
    }

    @GetMapping("/api/notes")
    public List<NoteResponse> getNotes() {
        return noteService.getAllNotes();
    }
}
