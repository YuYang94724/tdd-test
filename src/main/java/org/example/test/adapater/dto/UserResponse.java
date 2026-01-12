package org.example.test.adapater.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;

public record UserResponse(String userId, @JsonFormat(pattern = "yyyyMMdd") LocalDate date, String username) {
}
