package com.campuslink.service;

import com.campuslink.controller.*;
import com.campuslink.domain.Comment;
import com.campuslink.domain.Member;
import com.campuslink.domain.Post;
import com.campuslink.domain.PostStatus;
import com.campuslink.exception.PostNotFoundException;
import com.campuslink.repository.CommentRepository;
import com.campuslink.repository.MemberRepository;
import com.campuslink.repository.PostRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PostService {
    private final PostRepository postRepository;
    private final MemberRepository memberRepository;
    private final CommentRepository commentRepository;

    public PostService(PostRepository postRepository, MemberRepository memberRepository, CommentRepository commentRepository) {
        this.postRepository = postRepository;
        this.memberRepository = memberRepository;
        this.commentRepository = commentRepository;
    }

    private Post getPostOrThrow(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new PostNotFoundException(id));
    }

    public Long createPost(PostCreateRequest request) {
        Member member = memberRepository.findById(request.getMemberId())
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 회원입니다."));
        Post post = new Post(request.getTitle(), request.getContent(), request.getCapacity(), member);
        Post savedPost = postRepository.save(post);
        return savedPost.getId();
    }

    public List<PostSummaryResponse> findAllPosts() {
        List<Post> posts = postRepository.findAll();
        List<PostSummaryResponse> postSummaryResponses =
                posts.stream()
                        .map(post -> new PostSummaryResponse(
                                post.getId(),
                                post.getTitle(),
                                post.getMember().getName(),
                                post.getStatus(),
                                post.getCapacity()
                                )
                        )
                        .toList();
        return postSummaryResponses;
    }

    public PostResponse findPost(Long id) {
        Post post = getPostOrThrow(id);
        List<Comment> comments = commentRepository.findByPost(post);
        List<CommentResponse> commentResponses =
                comments.stream()
                        .map(comment -> CommentResponse.from(comment))
                        .toList();
        return new PostResponse(post,commentResponses);
    }


    @Transactional
    public void updatePost(Long id, PostUpdateRequest request) {
        Post post = getPostOrThrow(id);
        post.update(request.getTitle(), request.getContent(), request.getCapacity());
    }

    public void deletePost(Long id){
        Post post = getPostOrThrow(id);
        postRepository.delete(post);
    }

    @Transactional
    public void closePost(Long id) {
        Post post = getPostOrThrow(id);
        post.close();

    }

    public List<PostSummaryResponse> searchByTitle (String keyword){
        return postRepository.findByTitleContaining(keyword)
                .stream()
                .map(PostSummaryResponse::from)
                .toList();
    }

    public List<PostSummaryResponse> searchByStatus(PostStatus status){
        return postRepository.findByStatus(status)
                .stream()
                .map(PostSummaryResponse::from)
                .toList();
    }

    public List<PostSummaryResponse> searchByTitleAndStatus(String keyword, PostStatus status){
        return postRepository.findByTitleContainingAndStatus(keyword,status)
                .stream()
                .map(PostSummaryResponse::from)
                .toList();
    }

}
