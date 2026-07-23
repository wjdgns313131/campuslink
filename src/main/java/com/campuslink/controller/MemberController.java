package com.campuslink.controller;


import com.campuslink.dto.MemberCreateRequest;
import com.campuslink.dto.MemberResponse;
import com.campuslink.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/members")
public class MemberController {
    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @PostMapping
    public MemberResponse createMember(@Valid @RequestBody MemberCreateRequest request){
        return memberService.createMember(request);
    }

}
