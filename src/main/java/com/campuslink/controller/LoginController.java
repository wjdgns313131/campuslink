package com.campuslink.controller;


import com.campuslink.dto.LoginRequest;
import com.campuslink.dto.LoginResponse;
import com.campuslink.service.LoginService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class LoginController {

    private final LoginService LoginService;

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request){
        return LoginService.login(request);
    }
}
