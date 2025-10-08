package com.example.demo.controller;

import com.example.demo.entity.Fabric;
import com.example.demo.repository.FabricRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = {"http://localhost:5173", "https://fabric-frontend.vercel.app"})
public class ProductController {

    private final FabricRepository fabricRepository;

    public ProductController(FabricRepository fabricRepository) {
        this.fabricRepository = fabricRepository;
    }

    // 전체 제품 목록
    @GetMapping
    public List<Fabric> getAllProducts() {
        return fabricRepository.findAll();
    }

    // 제품 추가
    @PostMapping
    public Fabric addProduct(@RequestBody Fabric fabric) {
        return fabricRepository.save(fabric);
    }

    // 특정 제품 조회
    @GetMapping("/{id}")
    public Fabric getProductById(@PathVariable Long id) {
        return fabricRepository.findById(id).orElse(null);
    }
}
