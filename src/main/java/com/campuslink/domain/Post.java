package com.campuslink.domain;

import jakarta.persistence.*;

@Entity
public class Post {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Lob
    private String content;

    private int capacity;

    @Enumerated(EnumType.STRING)
    private PostStatus status;

    protected Post(){
    }
    public Post(String title, String content, int capacity){
        this.title = title;
        this.content = content;
        this.capacity = capacity;
        this.status = PostStatus.RECRUITING;
    }
    public void Update(String title, String content, int capacity){
        this.title = title;
        this.content = content;
        this.capacity = capacity;
    }
    public void close() {
        this.status = PostStatus.CLOSED;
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
