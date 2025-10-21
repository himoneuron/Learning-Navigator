package com.crio.learning_navigator.models;

import jakarta.persistence.*;
//import jakarta.validation.constraints.NotBlank;
//import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "exams")
@Getter
@Setter
@NoArgsConstructor
public class ExamEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "exam_id")
    private long examId;

    private String examName;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "subject_id", nullable=false)
    @JsonIgnoreProperties("students")
    private SubjectEntity subject;


    @ManyToMany(mappedBy = "registeredExams", fetch = FetchType.LAZY ,cascade = CascadeType.ALL)
    //@JsonIgnoreProperties
    @JsonBackReference("student-exam")
    private Set<StudentEntity> enrolledStudents = new HashSet<>();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ExamEntity that = (ExamEntity) o;
        return examId != 0 && examId == that.examId;
    }

    @Override
    public int hashCode() {
        return examId != 0 ? Objects.hash(examId) : getClass().hashCode();
    }
}