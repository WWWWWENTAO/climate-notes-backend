package com.tom.climatenotes.controller;

import com.tom.climatenotes.dto.NoteResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class NotesController {

    @GetMapping("/api/notes")
    public List<NoteResponse> getNotes() {
        NoteResponse note1 = new NoteResponse(
                1L,
                "What is climate change?",
                "Climate change refers to long-term shifts in temperature and weather patterns.",
                "climate"
        );

        NoteResponse note2 = new NoteResponse(
                2L,
                "What is carbon emission?",
                "Carbon emission usually refers to the release of carbon dioxide into the atmosphere.",
                "carbon"
        );

        return List.of(note1, note2);
    }
}
