package com.campuslink.service;

import com.campuslink.domain.Comment;
import com.campuslink.domain.Member;
import com.campuslink.domain.Post;
import com.campuslink.domain.PostStatus;
import com.campuslink.dto.*;
import com.campuslink.exception.PostNotFoundException;
import com.campuslink.repository.CommentRepository;
import com.campuslink.repository.PostRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PostService {
    private final PostRepository postRepository;
    private final CommentRepository commentRepository;

    public PostService(PostRepository postRepository, CommentRepository commentRepository) {
        this.postRepository = postRepository;
        this.commentRepository = commentRepository;
    }

    private Post getPostOrThrow(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new PostNotFoundException(id));
    }

    private void validateMember(Post post, Member loginMember) {
        if (!post.getMember().getId().equals(loginMember.getId())) {
            throw new IllegalArgumentException(
                    "게시글 작성자만 수정하거나 삭제할 수 있습니다."
            );
        }
    }

    public PostSummaryResponse createPost(PostCreateRequest request, Member member) {
        Post post = new Post(request.getTitle(), request.getContent(), request.getCapacity(), member);
        Post savedPost = postRepository.save(post);
        return PostSummaryResponse.from(savedPost);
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
    public void updatePost(Long id, PostUpdateRequest request, Member member) {
        Post post = getPostOrThrow(id);
        validateMember(post,member);
        post.update(request.getTitle(), request.getContent(), request.getCapacity());
    }

    public void deletePost(Long id, Member member){
        Post post = getPostOrThrow(id);
        validateMember(post,member);
        postRepository.delete(post);
    }

    @Transactional
    public void closePost(Long id,Member member) {
        Post post = getPostOrThrow(id);
        validateMember(post,member);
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
