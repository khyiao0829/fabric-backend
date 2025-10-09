package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable());
        http.cors(Customizer.withDefaults());

        http.authorizeHttpRequests(auth -> auth
            // ✅ 1️⃣ 공개된 엔드포인트
            .requestMatchers(HttpMethod.POST, "/api/auth/signup").permitAll()
            .requestMatchers(HttpMethod.GET, "/api/auth/verify").permitAll()
            .requestMatchers(HttpMethod.POST, "/api/auth/login").permitAll()

            // ✅ 2️⃣ 관리자만 접근 가능한 엔드포인트
            .requestMatchers("/api/admin/**").hasRole("ADMIN")

            // ✅ 3️⃣ 나머지는 로그인 필요 (또는 permitAll도 가능)
            .anyRequest().authenticated()
        );

        http.formLogin(login -> login.disable());
        http.logout(logout -> logout.disable());

        return http.build();
    }
}
