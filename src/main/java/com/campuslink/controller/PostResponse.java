package com.campuslink.controller;

import com.campuslink.domain.Post;
import com.campuslink.domain.PostStatus;

import java.util.List;

public class PostResponse {

    private  Long id;
    private  String title;
    private  String content;
    private  int capacity;
    private  PostStatus status;
    private  String memberName;
    private  List<CommentResponse> comments;

    public PostResponse(Post post, List<CommentResponse> comments) {
        this.id = post.getId();
        this.title = post.getTitle();
        this.content = post.getContent();
        this.capacity = post.getCapacity();
        this.status = post.getStatus();
        this.memberName = post.getMember().getName();
        this.comments = comments;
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

    public List<CommentResponse> getComments() {
        return comments;
    }
}