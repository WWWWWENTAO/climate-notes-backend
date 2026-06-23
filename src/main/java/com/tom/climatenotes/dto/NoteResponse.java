package com.tom.climatenotes.dto;

public class NoteResponse {

    private Long id;
    private String title;
    private String content;
    private String tag;

    public NoteResponse(Long id, String title, String content, String tag) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.tag = tag;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public String getTag() {
        return tag;
    }
}
