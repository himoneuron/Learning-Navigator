package com.crio.learning_navigator.models;

import jakarta.persistence.*;
//import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import com.fasterxml.jackson.annotation.JsonBackReference;
//import com.fasterxml.jackson.annotation.JsonIgnore;



@Entity
@Table(name = "subjects")
@Getter
@Setter
@NoArgsConstructor
public class SubjectEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "subject_id")
    private long subjectId;

    @Column(name = "subject_name", nullable = false)
    private String subjectName;

    @ManyToMany(mappedBy = "enrolledSubjects", fetch = FetchType.LAZY)
    //@JsonIgnore
   //The SubjectEntity has a set called registeredStudents to list which students are registered for it.
   @JsonBackReference("student-subject") 
   private Set<StudentEntity> registeredStudents = new HashSet<>();


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SubjectEntity that = (SubjectEntity) o;
        return subjectId != 0 && subjectId == that.subjectId;
    }

    @Override
    public int hashCode() {
        return subjectId != 0 ? Objects.hash(subjectId) : getClass().hashCode();
    }
}