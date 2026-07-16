package com.campuslink.controller;

import com.campuslink.domain.Member;
import com.campuslink.domain.MemberRole;
import com.campuslink.domain.MemberStatus;

public class MemberResponse {

    private final Long id;
    private final String name;
    private final String email;
    private final String department;
    private final int grade;
    private final MemberStatus status;
    private final MemberRole role;

    public MemberResponse(
            Long id,
            String name,
            String email,
            String department,
            int grade,
            MemberStatus status,
            MemberRole role
    ) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.grade = grade;
        this.status = status;
        this.role = role;
    }

    public static MemberResponse from(Member member) {
        return new MemberResponse(
                member.getId(),
                member.getName(),
                member.getEmail(),
                member.getDepartment(),
                member.getGrade(),
                member.getStatus(),
                member.getRole()
        );
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartment() {
        return department;
    }

    public int getGrade() {
        return grade;
    }

    public MemberStatus getStatus() {
        return status;
    }

    public MemberRole getRole() {
        return role;
    }
}