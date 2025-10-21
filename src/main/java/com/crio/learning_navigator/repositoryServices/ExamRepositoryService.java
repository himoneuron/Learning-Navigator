package com.crio.learning_navigator.repositoryServices;

import java.util.List;
import com.crio.learning_navigator.dto.Exam;
import com.crio.learning_navigator.exceptions.ExamNotFoundException;
import com.crio.learning_navigator.exceptions.SubjectNotFoundException;

public interface ExamRepositoryService {
    Exam createExam(long subjectId) throws SubjectNotFoundException;

    Exam findExamById(long examId) throws ExamNotFoundException;

    List<Exam> findAllExams();

    void deleteExam(long examId) throws ExamNotFoundException;
}