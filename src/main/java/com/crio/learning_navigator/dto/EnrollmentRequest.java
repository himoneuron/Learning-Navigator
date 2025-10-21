package com.crio.learning_navigator.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class EnrollmentRequest {
    @NotNull(message = "Subject ID cannot be null.")
    private Long subjectId;
}
