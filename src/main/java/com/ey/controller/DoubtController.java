package com.ey.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ey.dto.DoubtDto;
import com.ey.service.DoubtService;

@RestController
@RequestMapping("/api/doubts")
public class DoubtController {

    @Autowired
    private DoubtService doubtService;

    @PostMapping
    public ResponseEntity<DoubtDto> create(@RequestBody DoubtDto dto) {
        return ResponseEntity.ok(doubtService.create(dto));
    }

    @GetMapping
    public ResponseEntity<List<DoubtDto>> getAll() {
        return ResponseEntity.ok(doubtService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoubtDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(doubtService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DoubtDto> update(@PathVariable Long id, @RequestBody DoubtDto dto) {
        return ResponseEntity.ok(doubtService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        doubtService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
