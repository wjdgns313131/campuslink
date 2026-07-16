package com.campuslink.domain;

import jakarta.persistence.*;

@Entity
public class Member {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    private String password;

    private String department;

    private int grade;

    @Enumerated(EnumType.STRING)
    private MemberStatus status;

    @Enumerated(EnumType.STRING)
    private MemberRole role;

    protected Member(){
    }

    public Member( String name, String email, String password, String department, int grade) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.department = department;
        this.grade = grade;
        this.status = MemberStatus.ENROLLED;
        this.role = MemberRole.USER;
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

    public String getPassword() {
        return password;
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

