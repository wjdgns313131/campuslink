package com.campuslink.domain;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private Member member;

    @OneToMany(mappedBy = "post")
    private List<Comment> comments = new ArrayList<>();

    protected Post(){
    }
    public Post(String title, String content, int capacity, Member member){
        this.title = title;
        this.content = content;
        this.capacity = capacity;
        this.status = PostStatus.RECRUITING;
        this.member = member;
    }
    public void update(String title, String content, int capacity){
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

    public Member getMember() { return member;}

    public List<Comment> getComments() {
        return comments;
    }
}
