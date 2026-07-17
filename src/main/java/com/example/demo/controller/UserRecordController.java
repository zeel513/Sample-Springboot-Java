package com.example.demo.controller;

import com.example.demo.dto.UserRecordRequest;
import com.example.demo.dto.UserRecordResponse;
import com.example.demo.service.UserRecordService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/userrecords")
public class UserRecordController {

    private final UserRecordService userRecordService;

    public UserRecordController(UserRecordService userRecordService) {
        this.userRecordService = userRecordService;
    }

    @GetMapping
    public ResponseEntity<java.util.List<UserRecordResponse>> getAllUserRecords() {
        return ResponseEntity.ok(userRecordService.getAllUserRecords());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserRecordResponse> getUserRecord(@PathVariable Long id) {
        Optional<UserRecordResponse> response = userRecordService.getUserRecord(id);
        return response.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<UserRecordResponse> createUserRecord(@RequestBody UserRecordRequest request) {
        UserRecordResponse response = userRecordService.saveUserRecord(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
