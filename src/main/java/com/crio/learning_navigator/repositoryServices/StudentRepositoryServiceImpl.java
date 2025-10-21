package com.crio.learning_navigator.repositoryServices;
//import java.util.Optional;
import com.crio.learning_navigator.dto.Student;
import com.crio.learning_navigator.exceptions.*;
import com.crio.learning_navigator.models.ExamEntity;
import com.crio.learning_navigator.models.StudentEntity;
import com.crio.learning_navigator.models.SubjectEntity;
import com.crio.learning_navigator.repositories.ExamRepository;
import com.crio.learning_navigator.repositories.StudentRepository;
import com.crio.learning_navigator.repositories.SubjectRepository;
import jakarta.inject.Provider;
import org.hibernate.Hibernate;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentRepositoryServiceImpl implements StudentRepositoryService {

    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private SubjectRepository subjectRepository;
    @Autowired
    private ExamRepository examRepository;
    @Autowired
    private Provider<ModelMapper> modelMapperProvider;

    @Override
    @Transactional
    public Student createStudent(String studentName) {
        ModelMapper modelMapper = modelMapperProvider.get();
        StudentEntity studentEntity = new StudentEntity();
        studentEntity.setStudent_Name(studentName);
        return modelMapper.map(studentRepository.save(studentEntity), Student.class);
    }
/*    @Override
    @Transactional(readOnly = true)
    public Student findStudentById(long studentId) throws StudentNotFoundException {
    ModelMapper modelMapper = modelMapperProvider.get();
    
    // Use the method parameter 'studentId', not 'student_Id'.
    Optional<StudentEntity> maybeStudentEntity = studentRepository.findById(studentId);

    // Check if the Optional contains a value before using it.
    if (maybeStudentEntity.isPresent()) {
        StudentEntity studentEntity = maybeStudentEntity.get();
        return modelMapper.map(studentEntity, Student.class);
    } else {
        // Throw an exception if the student is not found.
        throw new StudentNotFoundException("Could not find student with ID: " + studentId);
    }
    }
 */

    @Override
    @Transactional(readOnly = true)
    public Student findStudentById(long studentId) throws StudentNotFoundException {
        ModelMapper modelMapper = modelMapperProvider.get();
        StudentEntity studentEntity = studentRepository.findById(studentId)
            .orElseThrow(() -> new StudentNotFoundException("Could not find student with ID: " + studentId));

    // FIX: Initialize lazy collections to prevent LazyInitializationException
        Hibernate.initialize(studentEntity.getEnrolledSubjects());
        Hibernate.initialize(studentEntity.getRegisteredExams());
    
        return modelMapper.map(studentEntity, Student.class);
    }
    
    @Override
    @Transactional
    public Student enrollStudentInSubject(long studentId, long subjectId)
            throws StudentNotFoundException, SubjectNotFoundException {
        ModelMapper modelMapper = modelMapperProvider.get();
        StudentEntity studentEntity = studentRepository.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException("Could not find student with ID: " + studentId));
        SubjectEntity subjectEntity = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new SubjectNotFoundException("Could not find subject with ID: " + subjectId));

        // FIX: This check now works reliably due to the corrected equals/hashCode
        if (studentEntity.getEnrolledSubjects().contains(subjectEntity)) {
            throw new DuplicateEnrollmentException("Student with id: " + studentId + " has already enrolled in subject");
        }

        studentEntity.getEnrolledSubjects().add(subjectEntity);
        studentRepository.save(studentEntity);
        // No need to call studentRepository.save() here, @Transactional handles it.
        return modelMapper.map(studentEntity, Student.class);
        }

        /* 
        @Override
        @Transactional
        public Student registerStudentForExam(long studentId, long examId)
            throws StudentNotFoundException, ExamNotFoundException, SubjectNotEnrolledException {
        
        StudentEntity studentEntity = studentRepository.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException("Could not find student with ID: " + studentId));
        ExamEntity examEntity = examRepository.findById(examId)
                .orElseThrow(() -> new ExamNotFoundException("Could not find exam with ID: " + examId));
    
        SubjectEntity requiredSubject = examEntity.getSubject();
        boolean isEnrolled = studentEntity.getEnrolledSubjects().stream()
                .anyMatch(subject -> subject.getSubjectId() == requiredSubject.getSubjectId());
        if (!isEnrolled) {
            throw new SubjectNotEnrolledException("Student must be enrolled in the corresponding subject to register for the exam.");
        }
        
        if (studentEntity.getRegisteredExams().contains(examEntity)) {
            throw new DuplicateEnrollmentException("Student has already enrolled for this exam.");
        }
    
        // Bidirectional update
        studentEntity.getRegisteredExams().add(examEntity);
        examEntity.getEnrolledStudents().add(studentEntity);
        studentRepository.save(studentEntity);
    
        // No need to save, @Transactional handles it because of the cascade options.
        ModelMapper modelMapper = modelMapperProvider.get();
        return modelMapper.map(studentEntity, Student.class);
        }
/*
*/

    // In StudentRepositoryServiceImpl.java
@Override
@Transactional
public Student registerStudentForExam(long studentId, long examId)
        throws StudentNotFoundException, ExamNotFoundException, SubjectNotEnrolledException {
    
    StudentEntity studentEntity = studentRepository.findById(studentId)
            .orElseThrow(() -> new StudentNotFoundException("Could not find student with ID: " + studentId));
    ExamEntity examEntity = examRepository.findById(examId)
            .orElseThrow(() -> new ExamNotFoundException("Could not find exam with ID: " + examId));

    SubjectEntity requiredSubject = examEntity.getSubject();
    boolean isEnrolled = studentEntity.getEnrolledSubjects().stream()
            .anyMatch(subject -> subject.getSubjectId() == requiredSubject.getSubjectId());
            
    if (!isEnrolled) {
        throw new SubjectNotEnrolledException("Student must be enrolled in the corresponding subject to register for the exam.");
    }
    
    if (studentEntity.getRegisteredExams().contains(examEntity)) {
        throw new DuplicateEnrollmentException(
            "Student with id: " + studentId + " has already enrolled for this particular exam with id: " + examId
        );
    }

    // Bidirectional update
    studentEntity.getRegisteredExams().add(examEntity);
    examEntity.getEnrolledStudents().add(studentEntity);

    // No explicit save needed. @Transactional will handle it.
    
    ModelMapper modelMapper = modelMapperProvider.get();
    return modelMapper.map(studentEntity, Student.class);
}

    @Override
    @Transactional(readOnly = true)
    public List<Student> findAllStudents() {
        List<StudentEntity> studentEntities = studentRepository.findAll();
        
        // FIX: Initialize collections for each student to solve the N+1 query problem
        // and prevent LazyInitializationException when serializing the response.
        studentEntities.forEach(student -> {
            Hibernate.initialize(student.getEnrolledSubjects());
            Hibernate.initialize(student.getRegisteredExams());
        });

        return mapToStudentList(studentEntities);
    }


    @Override
    @Transactional
    public void deleteStudent(long studentId) throws StudentNotFoundException {
        if (!studentRepository.existsById(studentId)) {
            throw new StudentNotFoundException("Could not find student with ID: " + studentId);
        }
        studentRepository.deleteById(studentId);
    }

    private List<Student> mapToStudentList(List<StudentEntity> studentEntities) {
        ModelMapper modelMapper = modelMapperProvider.get();
        return studentEntities.stream()
               .map(entity -> modelMapper.map(entity, Student.class))
               .collect(Collectors.toList());
    }
}