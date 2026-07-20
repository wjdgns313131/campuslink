package com.campuslink.controller;

import jakarta.validation.constraints.NotBlank;

public class CommentUpdateRequest {

    @NotBlank(message = "내용은 비어 있을 수 없습니다")
    private String content;

    public String getContent() {
        return content;
    }
}
