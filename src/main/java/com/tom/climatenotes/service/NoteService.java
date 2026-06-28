package com.tom.climatenotes.service;

import com.tom.climatenotes.dto.NoteResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteService {

    public List<NoteResponse> getAllNotes() {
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
