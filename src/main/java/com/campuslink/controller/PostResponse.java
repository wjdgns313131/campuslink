package com.campuslink.controller;

import com.campuslink.domain.PostStatus;

public class PostResponse {

    private final Long id;
    private final String title;
    private final String content;
    private final int capacity;
    private final PostStatus status;

    public PostResponse(
            Long id,
            String title,
            String content,
            int capacity,
            PostStatus status
    ) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.capacity = capacity;
        this.status = status;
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

    public int getCapacity() {
        return capacity;
    }

    public PostStatus getStatus() {
        return status;
    }
}