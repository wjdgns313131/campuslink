package com.campuslink.controller;

import com.campuslink.domain.Post;
import com.campuslink.domain.PostStatus;

public class PostResponse {

    private final Long id;
    private final String title;
    private final String content;
    private final int capacity;
    private final PostStatus status;
    private final String memberName;

    public PostResponse(Post post) {
        this.id = post.getId();
        this.title = post.getTitle();
        this.content = post.getContent();
        this.capacity = post.getCapacity();
        this.status = post.getStatus();
        this.memberName = post.getMember().getName();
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

    public String getMemberName() {return memberName;}
}