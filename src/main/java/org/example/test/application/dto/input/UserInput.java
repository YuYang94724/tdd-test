package org.example.test.application.dto.input;

import java.time.LocalDate;

public record UserInput(
        String userId,
        LocalDate date
) {
}
