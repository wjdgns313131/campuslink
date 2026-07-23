package com.campuslink.dto;


import com.campuslink.domain.MemberRole;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LoginResponse {

    private String accessToken;
    private Long memberId;
    private String name;
    private String email;
    private MemberRole memberRole;

    public LoginResponse(String accessToken, String email, Long memberId, MemberRole memberRole, String name) {
        this.accessToken = accessToken;
        this.email = email;
        this.memberId = memberId;
        this.memberRole = memberRole;
        this.name = name;
    }
}


