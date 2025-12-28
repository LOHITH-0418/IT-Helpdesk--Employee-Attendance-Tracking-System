package com.examly.springapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.repository.AttendanceLogRepository;

@RestController
@RequestMapping("/attendancelogs")
public class AttendanceLogController {

    private final AttendanceLogRepository repo;

    public AttendanceLogController(AttendanceLogRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public ResponseEntity<AttendanceLog> addLog(@RequestBody AttendanceLog log) {
        repo.save(log);
        
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<AttendanceLog> updateLog(@PathVariable Long id, @RequestBody AttendanceLog log) {
        AttendanceLog exist = repo.findById(id).orElse(null);
        exist.setCheckOutTime(log.getCheckOutTime());
        repo.save(exist);
        return ResponseEntity.status(HttpStatus.OK).body(log);
    }

    @GetMapping
    public List<AttendanceLog> getAllLogs() {
        return repo.findAll();
    }
}

