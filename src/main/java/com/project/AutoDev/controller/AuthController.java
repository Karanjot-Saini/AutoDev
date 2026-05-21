package com.project.AutoDev.controller;


import com.project.AutoDev.dto.auth.AuthResponse;
import com.project.AutoDev.dto.auth.LoginRequest;
import com.project.AutoDev.dto.auth.SignUpRequest;
import com.project.AutoDev.dto.auth.UserProfileResponse;
import com.project.AutoDev.service.AuthService;
import com.project.AutoDev.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {


    private AuthService authService;
    private UserService userService;


    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(SignUpRequest request){
       return ResponseEntity.ok(authService.signup(request));

    }
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(LoginRequest loginRequest) {
        return ResponseEntity.ok(authService.login(loginRequest));
    }

    @GetMapping("/me")
    public  ResponseEntity<UserProfileResponse> getProfile(){
        Long userId=1L;

        return ResponseEntity.ok(userService.getProfile(userId));
    }


}
