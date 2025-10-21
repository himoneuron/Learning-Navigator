
package com.crio.learning_navigator.services;

import com.crio.learning_navigator.dto.Student;
import com.crio.learning_navigator.exceptions.ExamNotFoundException;
import com.crio.learning_navigator.exceptions.StudentNotFoundException;
import com.crio.learning_navigator.exceptions.SubjectNotEnrolledException;
import com.crio.learning_navigator.exceptions.SubjectNotFoundException;
import com.crio.learning_navigator.exchanges.RegisterStudentRequest;
import com.crio.learning_navigator.repositoryServices.StudentRepositoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // Use Spring's annotation

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepositoryService studentRepositoryService;

    @Override
    @Transactional
    public Student registerStudent(RegisterStudentRequest registerStudentRequest) {
        return studentRepositoryService.createStudent(registerStudentRequest.getName());
    }

    @Override
    public Student findStudentById(long studentId) throws StudentNotFoundException {
        return studentRepositoryService.findStudentById(studentId);
    }

    @Override
    @Transactional
    public Student enrollStudentInSubject(long studentId, long subjectId) throws StudentNotFoundException, SubjectNotFoundException {
        return studentRepositoryService.enrollStudentInSubject(studentId, subjectId);
    }

    @Override
    @Transactional
    public Student registerStudentForExam(long studentId, long examId) throws StudentNotFoundException, ExamNotFoundException, SubjectNotEnrolledException {
        return studentRepositoryService.registerStudentForExam(studentId, examId);
    }

    @Override
    public List<Student> findAllStudents() {
        return studentRepositoryService.findAllStudents();
    }

    @Override
    @Transactional
    public void deregisterStudent(long studentId) throws StudentNotFoundException {
        studentRepositoryService.deleteStudent(studentId);
    }

    // This method is redundant as enrollStudentInSubject serves the same purpose.
    // Kept for interface compliance, but delegates to the correct method.
    @Override
    public Student enrollStudent(long studentId, Long subjectId)
            throws StudentNotFoundException, SubjectNotFoundException {
        return this.enrollStudentInSubject(studentId, subjectId);
    }
}