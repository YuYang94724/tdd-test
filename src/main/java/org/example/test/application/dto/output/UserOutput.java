package org.example.test.application.dto.output;

import java.time.LocalDate;

public record UserOutput(String userId, LocalDate date, String username) {
}
