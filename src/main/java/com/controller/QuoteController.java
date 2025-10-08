package com.example.demo.controller;

import com.example.demo.entity.Quote;
import com.example.demo.repository.QuoteRepository;
import com.example.demo.service.EmailService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/quotes")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class QuoteController {
    private final QuoteRepository quoteRepository;
    private final EmailService emailService;

    public QuoteController(QuoteRepository quoteRepository, EmailService emailService) {
        this.quoteRepository = quoteRepository;
        this.emailService = emailService;
    }

    @PostMapping
    public Quote createQuote(@RequestBody Quote quote) {
        Quote saved = quoteRepository.save(quote);

        // ✅ 이메일 발송
        emailService.sendQuoteNotification(
                "your_email@gmail.com", // 관리자 이메일
                quote.getName(),
                quote.getProduct(),
                quote.getQuantity(),
                quote.getMessage()
        );

        return saved;
    }

    @GetMapping
    public List<Quote> getAllQuotes() {
        return quoteRepository.findAll();
    }
}
