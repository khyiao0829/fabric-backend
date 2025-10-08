package com.example.demo.controller;

import com.example.demo.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // ✅ 회원가입 - JSON body 받기
    @PostMapping("/signup")
    public String signup(@RequestBody SignupRequest request) {
        String token = authService.signup(request.getEmail(), request.getPassword(), request.getUsername());
        return "Signup success! Verify your email using token: " + token;
    }

    // ✅ 로그인 - JSON body 받기
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        return authService.login(request.getEmail(), request.getPassword());
    }

    // ✅ 이메일 인증 (GET 그대로 유지)
    @GetMapping("/verify")
    public String verify(@RequestParam String token) {
        authService.verifyEmail(token);
        return "Email verified successfully!";
    }

    // ✅ 내부 DTO 클래스
    public static class SignupRequest {
        private String email;
        private String password;
        private String username;
        public String getEmail() { return email; }
        public String getPassword() { return password; }
        public String getUsername() { return username; }
        public void setEmail(String email) { this.email = email; }
        public void setPassword(String password) { this.password = password; }
        public void setUsername(String username) { this.username = username; }
    }

    public static class LoginRequest {
        private String email;
        private String password;
        public String getEmail() { return email; }
        public String getPassword() { return password; }
        public void setEmail(String email) { this.email = email; }
        public void setPassword(String password) { this.password = password; }
    }
}
