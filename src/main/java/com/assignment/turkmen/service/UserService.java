package com.assignment.turkmen.service;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class UserService {

    // Mock user database (for assignment only)
    private static final Map<Long, String> MOCK_USER_DB = Map.of(
            1L, "Alice",
            2L, "Bob",
            3L, "Charlie"
    );

    public String getUserNameById(Long userId) {
        return MOCK_USER_DB.getOrDefault(userId, "Unknown User");
    }
}

