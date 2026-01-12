package org.example.test.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BindRequest {
    private List<String> fieldType;
    private String type;
    @DateTimeFormat(pattern = "HHmmss")
    private LocalTime from;
    @DateTimeFormat(pattern = "HHmmss")
    private LocalTime to;
}
