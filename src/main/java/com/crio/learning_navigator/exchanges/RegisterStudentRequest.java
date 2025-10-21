package com.crio.learning_navigator.exchanges;


import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonProperty;

@Data
@NoArgsConstructor
public class RegisterStudentRequest {

    @NotEmpty
    @JsonProperty("name") // Maps the JSON key "name" to this field
    private String name;
}