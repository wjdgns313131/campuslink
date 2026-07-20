package com.campuslink.controller;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CommentCreateRequest {

    @NotBlank(message = "댓글 내용을 입력해주세요.")
    private String content;

    @NotNull(message = "작성자는 필수입니다.")
    private Long memberId;

    @NotNull(message = "게시글은 필수입니다.")
    private Long postId;

    public String getContent() {
        return content;
    }

    public Long getMemberId() {
        return memberId;
    }

    public Long getPostId() {
        return postId;
    }
}
