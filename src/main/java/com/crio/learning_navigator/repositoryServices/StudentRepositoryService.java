package com.crio.learning_navigator.repositoryServices;



import java.util.List;

import com.crio.learning_navigator.dto.Student;

import com.crio.learning_navigator.exceptions.ExamNotFoundException;

import com.crio.learning_navigator.exceptions.StudentNotFoundException;

import com.crio.learning_navigator.exceptions.SubjectNotEnrolledException;

import com.crio.learning_navigator.exceptions.SubjectNotFoundException;



public interface StudentRepositoryService {

Student createStudent(String studentName);
 Student findStudentById(long studentId) throws StudentNotFoundException;
 Student enrollStudentInSubject(long studentId, long subjectId) throws StudentNotFoundException, SubjectNotFoundException;

 Student registerStudentForExam(long studentId, long examId) throws StudentNotFoundException, ExamNotFoundException, SubjectNotEnrolledException, SubjectNotEnrolledException, SubjectNotEnrolledException;
List<Student> findAllStudents();

void deleteStudent(long studentId) throws StudentNotFoundException;

}