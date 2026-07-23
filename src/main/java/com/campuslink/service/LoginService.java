package com.campuslink.service;

import com.campuslink.domain.Member;
import com.campuslink.dto.LoginRequest;
import com.campuslink.dto.LoginResponse;
import com.campuslink.repository.MemberRepository;
import com.campuslink.security.JwtProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginService {

    private final MemberRepository memberRepository;
    private final JwtProvider jwtProvider;

    public LoginResponse login(LoginRequest request){
        Member member = memberRepository.findByEmail(request.getEmail())
                .orElseThrow(()-> new IllegalArgumentException("존재하지 않는 회원입니다."));

        if(!member.getPassword().equals(request.getPassword())){
            throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
        }

        String accessToken =  jwtProvider.createAccessToken(member.getId());

        return new LoginResponse(
                accessToken,
                member.getId(),
                member.getName(),
                member.getEmail(),
                member.getRole()
        );

    }
}
