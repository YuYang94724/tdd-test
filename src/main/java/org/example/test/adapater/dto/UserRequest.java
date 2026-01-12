package org.example.test.adapater.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.example.test.application.dto.input.UserInput;

import java.time.LocalDate;

public record UserRequest(
        String userId,
        @JsonFormat(pattern = "yyyyMMdd")
        LocalDate date
) {

}
