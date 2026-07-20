package com.campuslink.controller;

import com.campuslink.domain.Post;
import com.campuslink.domain.PostStatus;

public class PostSummaryResponse {
    private  Long id;
    private String title;
    private String memberName;
    private PostStatus status;
    private int capacity;

    public PostSummaryResponse(Long id, String title, String memberName, PostStatus status, int capacity) {
        this.capacity = capacity;
        this.id = id;
        this.memberName = memberName;
        this.status = status;
        this.title = title;
    }

    public static PostSummaryResponse from(Post post){
       return new PostSummaryResponse(
               post.getId(),
               post.getTitle(),
               post.getMember().getName(),
               post.getStatus(),
               post.getCapacity()
       );
    }

    public int getCapacity() {
        return capacity;
    }

    public Long getId() {
        return id;
    }

    public String getMemberName() {
        return memberName;
    }

    public PostStatus getStatus() {
        return status;
    }

    public String getTitle() {
        return title;
    }
}
