package com.crio.learning_navigator.dto;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@EqualsAndHashCode(exclude = {"enrolledStudents"})
public class Exam {
   
    private long id;
    @JsonIgnore
    private Subject subject;

    @JsonIgnore
    private Set<Student> enrolledStudents;
    
    @JsonProperty("examName")
    public String getExamName() {
        if (subject!= null && subject.getName()!= null) {
            return subject.getName() + " EXAM";
        }
        return null;
    }
}