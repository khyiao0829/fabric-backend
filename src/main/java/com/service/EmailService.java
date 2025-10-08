package com.example.demo.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendQuoteNotification(String to, String name, String product, int quantity, String message) {
        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo(to);
        mail.setSubject("[FABRIC EXPORT] 새로운 견적 요청이 도착했습니다");
        mail.setText(
                "이름: " + name + "\n" +
                "제품명: " + product + "\n" +
                "수량: " + quantity + "\n" +
                "요청 내용: " + message
        );
        mailSender.send(mail);
    }
}
