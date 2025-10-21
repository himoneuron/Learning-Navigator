package com.crio.learning_navigator.models;

//import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
//import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "students")
@NoArgsConstructor
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id")
    private long student_id;

    @Column(name = "student_name", nullable = false)
    private String student_Name;

    @ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
        name = "student_subject_enrollments",
        joinColumns = @JoinColumn(name = "student_id"),
        inverseJoinColumns = @JoinColumn(name = "subject_id")
    )
    //@JsonIgnoreProperties("students")
    //The StudentEntity has a set called enrolledSubjects to list which subjects it is enrolled in
    @JsonManagedReference("student-subject")
    private Set<SubjectEntity> enrolledSubjects = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
        name = "student_exam_registrations",
        joinColumns = @JoinColumn(name = "student_id"),
        inverseJoinColumns = @JoinColumn(name = "exam_id")
    )
    //@JsonIgnoreProperties("students")
    @JsonManagedReference("student-exam")
    private Set<ExamEntity> registeredExams = new HashSet<>();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        StudentEntity that = (StudentEntity) o;
        // Use the ID for comparison, but only if it's not zero (i.e., persisted).
        return student_id != 0 && student_id == that.student_id;
    }

    @Override
    public int hashCode() {
        // Use a fixed value for new entities, and the ID's hashcode for persisted ones.
        return student_id != 0 ? Objects.hash(student_id) : getClass().hashCode();
    }
}