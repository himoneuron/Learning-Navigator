package com.crio.learning_navigator.services;

import java.util.List;
import com.crio.learning_navigator.dto.Student;
import com.crio.learning_navigator.exceptions.ExamNotFoundException;
import com.crio.learning_navigator.exceptions.StudentNotFoundException;
import com.crio.learning_navigator.exceptions.SubjectNotEnrolledException;
import com.crio.learning_navigator.exceptions.SubjectNotFoundException;
import com.crio.learning_navigator.exchanges.RegisterStudentRequest;


public interface StudentService {
    Student registerStudent(RegisterStudentRequest registerStudentRequest);

    Student findStudentById(long studentId) throws StudentNotFoundException;

    Student enrollStudentInSubject(long studentId, long subjectId) throws StudentNotFoundException, SubjectNotFoundException;

    Student registerStudentForExam(long studentId, long examId) throws StudentNotFoundException, ExamNotFoundException, SubjectNotEnrolledException;

    List<Student> findAllStudents();

    void deregisterStudent(long studentId) throws StudentNotFoundException;

    Student enrollStudent(long studentId, Long subjectId) throws StudentNotFoundException, SubjectNotFoundException;
    
}