package com.crio.learning_navigator.dto;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@EqualsAndHashCode(exclude = {"registeredStudents"})
public class Subject {
   
    private long id;  
    
    @JsonProperty("subjectName")
    private String name;

    @JsonIgnore
    private Set<Student> registeredStudents;
}