package com.example.demo.controller;

import com.example.demo.entity.Fabric;
import com.example.demo.repository.FabricRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/fabrics")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000") // ✅ React 허용
public class FabricController {

    private final FabricRepository fabricRepository;

    // READ 전체
    @GetMapping
    public List<Fabric> getAll() {
        return fabricRepository.findAll();
    }

    // CREATE
    @PostMapping
    public Fabric create(@RequestBody Fabric fabric) {
        return fabricRepository.save(fabric);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Fabric update(@PathVariable Long id, @RequestBody Fabric updated) {
        Fabric fabric = fabricRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Fabric not found"));
        fabric.setName(updated.getName());
        fabric.setColor(updated.getColor());
        fabric.setMaterial(updated.getMaterial());
        fabric.setPrice(updated.getPrice());
        fabric.setStock(updated.getStock());
        return fabricRepository.save(fabric);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        fabricRepository.deleteById(id);
    }
}
