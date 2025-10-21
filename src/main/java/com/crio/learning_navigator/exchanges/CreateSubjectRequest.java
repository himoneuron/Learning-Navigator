package com.crio.learning_navigator.exchanges;


import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonProperty;

@Data
@NoArgsConstructor
public class CreateSubjectRequest {
    
    @NotEmpty(message = "Subject name cannot be null or empty")
    @JsonProperty("subjectName")
    private String subjectName;
}