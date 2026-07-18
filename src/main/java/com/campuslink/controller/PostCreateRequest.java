package com.campuslink.controller;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PostCreateRequest {

    @NotBlank(message = "제목은 비어 있을 수 없습니다.")
    private String title;

    @NotBlank(message = "내용은 비어 있을 수 없습니다.")
    private String content;

    @Min(value = 1, message = "모집 인원은 1명 이상이어야 합니다.")
    private int capacity;

    @NotNull(message = "작성자는 필수입니다.")
    private Long memberId;

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public int getCapacity() {
        return capacity;
    }

    public Long getMemberId() { return memberId;}

    public void setTitle(String title) {
        this.title = title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

}
