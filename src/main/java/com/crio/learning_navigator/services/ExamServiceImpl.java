package com.crio.learning_navigator.services;

import jakarta.transaction.Transactional;
import java.util.List;
import com.crio.learning_navigator.dto.Exam;
import com.crio.learning_navigator.exceptions.ExamNotFoundException;
import com.crio.learning_navigator.exceptions.SubjectNotFoundException;

import com.crio.learning_navigator.repositoryServices.ExamRepositoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;





@Service
public class ExamServiceImpl implements ExamService {

    @Autowired
    private ExamRepositoryService examRepositoryService;

    @Override
    @Transactional
    public Exam createExam(long subjectId) throws SubjectNotFoundException {
        return examRepositoryService.createExam(subjectId);
    }

    @Override
    public Exam findExamById(long examId) throws ExamNotFoundException {
        Exam exam = examRepositoryService.findExamById(examId);
        return exam;
    }

    @Override
    public List<Exam> findAllExams() {
        List<Exam> exams = examRepositoryService.findAllExams();
        return exams;
    }

    @Override
    public void deleteExam(long examId) throws ExamNotFoundException {
        examRepositoryService.deleteExam(examId);
    }

  
}