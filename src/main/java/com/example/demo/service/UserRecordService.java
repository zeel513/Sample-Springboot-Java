package com.example.demo.service;

import com.example.demo.dto.UserRecordRequest;
import com.example.demo.dto.UserRecordResponse;
import com.example.demo.model.UserRecord;
import com.example.demo.repository.UserRecordRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserRecordService {

    private final UserRecordRepository userRecordRepository;

    public UserRecordService(UserRecordRepository userRecordRepository) {
        this.userRecordRepository = userRecordRepository;
    }

    public Optional<UserRecordResponse> getUserRecord(Long id) {
        return userRecordRepository.findById(id)
                .map(this::toResponse);
    }

    public List<UserRecordResponse> getAllUserRecords() {
        return userRecordRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public UserRecordResponse saveUserRecord(UserRecordRequest request) {
        UserRecord userRecord = new UserRecord(
                request.getFirstName(),
                request.getLastName(),
                request.getEmail(),
                request.getAge()
        );
        UserRecord saved = userRecordRepository.save(userRecord);
        return toResponse(saved);
    }

    private UserRecordResponse toResponse(UserRecord userRecord) {
        return new UserRecordResponse(
                userRecord.getUserId(),
                userRecord.getFirstName(),
                userRecord.getLastName(),
                userRecord.getEmail(),
                userRecord.getAge()
        );
    }
}
