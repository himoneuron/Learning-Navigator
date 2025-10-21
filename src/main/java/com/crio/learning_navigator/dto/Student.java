package com.crio.learning_navigator.dto;



import java.util.HashSet;
import java.util.Set;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@EqualsAndHashCode(exclude = {"enrolledSubjects", "enrolledExams"})
public class Student {

    private long id;

    private String name;

    private Set<Subject> enrolledSubjects= new HashSet<>();

    private Set<Exam> enrolledExams= new HashSet<>();
    
}