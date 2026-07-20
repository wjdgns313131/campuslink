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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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

    public PageResponse<PostSummaryResponse> findAllPosts(Pageable pageable) {
        Page<PostSummaryResponse> posts = postRepository.findAll(pageable)
                .map(PostSummaryResponse::from);
        return new PageResponse<>(posts);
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

    public PageResponse<PostSummaryResponse> searchByTitle (String keyword,Pageable pageable){
        Page<PostSummaryResponse> response = postRepository.findByTitleContaining(keyword,pageable)
                .map(PostSummaryResponse::from);
        return new PageResponse<>(response);

    }

    public PageResponse<PostSummaryResponse> searchByStatus(PostStatus status, Pageable pageable){
        Page<PostSummaryResponse> response = postRepository.findByStatus(status,pageable)
                .map(PostSummaryResponse::from);
        return new PageResponse<>(response);
    }

    public PageResponse<PostSummaryResponse> searchByTitleAndStatus(String keyword, PostStatus status, Pageable pageable){
        Page<PostSummaryResponse> response = postRepository.findByTitleContainingAndStatus(keyword,status,pageable)
                .map(PostSummaryResponse::from);
        return new PageResponse<>(response);
    }

}
