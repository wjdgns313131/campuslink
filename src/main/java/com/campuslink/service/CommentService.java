package com.campuslink.service;

import com.campuslink.dto.CommentCreateRequest;
import com.campuslink.dto.CommentResponse;
import com.campuslink.dto.CommentUpdateRequest;
import com.campuslink.domain.Comment;
import com.campuslink.domain.Member;
import com.campuslink.domain.Post;
import com.campuslink.repository.CommentRepository;
import com.campuslink.repository.PostRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CommentService {
    private final CommentRepository commentRepository;
    private final PostRepository postRepository;

    public CommentService(CommentRepository commentRepository, PostRepository postRepository) {
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
    }

    private void validateMember(Comment comment, Member loginMember) {
        if (!comment.getMember().getId().equals(loginMember.getId())) {
            throw new IllegalArgumentException(
                    "댓글 작성자만 수정하거나 삭제할 수 있습니다."
            );
        }
    }

    public CommentResponse createComment(CommentCreateRequest request,Member member){
        Post post = postRepository.findById(request.getPostId())
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 게시글입니다"));

        Comment comment = new Comment(
                request.getContent(),
                member,
                post
        );
        Comment savedComment = commentRepository.save(comment);
        return CommentResponse.from(savedComment);

    }

    public CommentResponse findComment (Long id){
        Comment comment = commentRepository.findById(id).
                orElseThrow(()-> new IllegalArgumentException("존재하지 않는 댓글입니다."));
        return CommentResponse.from(comment);

    }


    @Transactional
    public CommentResponse updateComment (Long id, CommentUpdateRequest request,Member member){
        Comment comment = commentRepository.findById(id).
                orElseThrow(()->new IllegalArgumentException("존재하지 않는 댓글입니다."));

        validateMember(comment,member);

        comment.update(request.getContent());

        return CommentResponse.from(comment);
    }

    @Transactional
    public void deleteComment (Long id, Member member){
        Comment comment = commentRepository.findById(id).
                orElseThrow(()->new IllegalArgumentException("존재하지 않는 댓글입니다."));
        validateMember(comment,member);
        commentRepository.delete(comment);
    }
}
