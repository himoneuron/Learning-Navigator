package com.crio.learning_navigator.services;
import java.util.List;
import com.crio.learning_navigator.dto.Exam;
import com.crio.learning_navigator.exceptions.ExamNotFoundException;
import com.crio.learning_navigator.exceptions.SubjectNotFoundException;




public interface ExamService {
    
    Exam createExam(long subjectId) throws SubjectNotFoundException;

    Exam findExamById(long examId) throws ExamNotFoundException;

    List<Exam> findAllExams();

    void deleteExam(long examId) throws ExamNotFoundException;
    
}