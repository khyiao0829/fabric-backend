package com.example.demo.config;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class DataInit {

  @Bean
  CommandLineRunner initAdmin(UserRepository repo, BCryptPasswordEncoder encoder) {
    return args -> {
      // 환경변수로만 초기 1회 시드 (없으면 스킵)
      String initUser = System.getenv("ADMIN_INIT_USERNAME");
      String initPass = System.getenv("ADMIN_INIT_PASSWORD");

      if (initUser != null && initPass != null) {
        repo.findByUsername(initUser).orElseGet(() -> {
          User u = new User();
          u.setUsername(initUser);
          u.setPassword(encoder.encode(initPass)); // BCrypt 해시 저장
          u.setRole("ADMIN");
          System.out.println("✅ Admin user created: " + initUser);
          return repo.save(u);
        });
      } else {
        System.out.println("ℹ️ ADMIN_INIT_* env not set. Skipping admin seeding.");
      }
    };
  }
}
