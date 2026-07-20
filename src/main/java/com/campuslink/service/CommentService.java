package com.campuslink.service;

import com.campuslink.controller.CommentCreateRequest;
import com.campuslink.controller.CommentResponse;
import com.campuslink.controller.CommentUpdateRequest;
import com.campuslink.controller.PostResponse;
import com.campuslink.domain.Comment;
import com.campuslink.domain.Member;
import com.campuslink.domain.Post;
import com.campuslink.repository.CommentRepository;
import com.campuslink.repository.MemberRepository;
import com.campuslink.repository.PostRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CommentService {
    private final CommentRepository commentRepository;
    private final MemberRepository memberRepository;
    private final PostRepository postRepository;

    public CommentService(CommentRepository commentRepository, MemberRepository memberRepository, PostRepository postRepository) {
        this.commentRepository = commentRepository;
        this.memberRepository = memberRepository;
        this.postRepository = postRepository;
    }

    public CommentResponse createComment(CommentCreateRequest request){
        Member member = memberRepository.findById(request.getMemberId())
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 회원입니다."));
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
    public CommentResponse updateComment (Long id, CommentUpdateRequest request){
        Comment comment = commentRepository.findById(id).
                orElseThrow(()->new IllegalArgumentException("존재하지 않는 댓글입니다."));
        comment.update(request.getContent());

        return CommentResponse.from(comment);
    }

    @Transactional
    public void deleteComment (Long id){
        Comment comment = commentRepository.findById(id).
                orElseThrow(()->new IllegalArgumentException("존재하지 않는 댓글입니다."));
        commentRepository.delete(comment);
    }
}
