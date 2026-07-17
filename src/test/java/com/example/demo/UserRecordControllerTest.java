package com.example.demo;

import com.example.demo.controller.UserRecordController;
import com.example.demo.dto.UserRecordRequest;
import com.example.demo.dto.UserRecordResponse;
import com.example.demo.service.UserRecordService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserRecordController.class)
class UserRecordControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private UserRecordService userRecordService;

    @Test
    void shouldGetUserRecordById() throws Exception {
        UserRecordResponse response = new UserRecordResponse(1L, "Jane", "Doe", "jane@example.com", 30);
        when(userRecordService.getUserRecord(1L)).thenReturn(Optional.of(response));

        mockMvc.perform(get("/api/userrecords/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.user_id").value(1))
                .andExpect(jsonPath("$.first_name").value("Jane"));
    }

    @Test
    void shouldListUserRecords() throws Exception {
        UserRecordResponse response = new UserRecordResponse(1L, "Jane", "Doe", "jane@example.com", 30);
        when(userRecordService.getAllUserRecords()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/userrecords"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].user_id").value(1))
                .andExpect(jsonPath("$[0].first_name").value("Jane"));
    }

    @Test
    void shouldCreateUserRecord() throws Exception {
        UserRecordRequest request = new UserRecordRequest("John", "Smith", "john@example.com", 25);
        UserRecordResponse response = new UserRecordResponse(2L, "John", "Smith", "john@example.com", 25);
        when(userRecordService.saveUserRecord(any(UserRecordRequest.class))).thenReturn(response);

        mockMvc.perform(post("/api/userrecords")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.user_id").value(2))
                .andExpect(jsonPath("$.email").value("john@example.com"));
    }
}
