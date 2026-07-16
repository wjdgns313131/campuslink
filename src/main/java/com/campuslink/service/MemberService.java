package com.campuslink.service;

import com.campuslink.controller.MemberCreateRequest;
import com.campuslink.controller.MemberResponse;
import com.campuslink.domain.Member;
import com.campuslink.exception.DuplicateEmailException;
import com.campuslink.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MemberService {

    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @Transactional
    public MemberResponse createMember(MemberCreateRequest request){
        if(memberRepository.existsByEmail(request.getEmail())){
            throw new DuplicateEmailException(request.getEmail());
        }
        Member member = new Member(
                request.getName(),
                request.getEmail(),
                request.getPassword(),
                request.getDepartment(),
                request.getGrade()
        );
        Member savedmember = memberRepository.save(member);

        return MemberResponse.from(savedmember);
    }
}
