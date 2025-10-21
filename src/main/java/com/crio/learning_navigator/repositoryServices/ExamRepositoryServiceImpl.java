package com.crio.learning_navigator.repositoryServices;

import com.crio.learning_navigator.dto.Exam;
import com.crio.learning_navigator.exceptions.ExamNotFoundException;
import com.crio.learning_navigator.exceptions.SubjectNotFoundException;
import com.crio.learning_navigator.models.ExamEntity;
import com.crio.learning_navigator.models.SubjectEntity;
import com.crio.learning_navigator.repositories.ExamRepository;
import com.crio.learning_navigator.repositories.SubjectRepository;
import jakarta.inject.Provider;
import org.hibernate.Hibernate;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // Use Spring's Transactional annotation

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExamRepositoryServiceImpl implements ExamRepositoryService {

    @Autowired
    private ExamRepository examRepository;
    @Autowired
    private SubjectRepository subjectRepository;
    @Autowired
    private Provider<ModelMapper> modelMapperProvider;

    @Override
    @Transactional
    public Exam createExam(long subjectId) throws SubjectNotFoundException {
        ModelMapper modelMapper = modelMapperProvider.get();
        SubjectEntity subjectEntity = subjectRepository.findById(subjectId)
               .orElseThrow(() -> new SubjectNotFoundException("Could not find subject with ID: " + subjectId));

        ExamEntity examEntity = new ExamEntity();
        examEntity.setSubject(subjectEntity);
        examEntity.setExamName(subjectEntity.getSubjectName() + " EXAM");
        ExamEntity savedExam = examRepository.save(examEntity);
        return modelMapper.map(savedExam, Exam.class);
    }

    @Override
    @Transactional(readOnly = true)
    public Exam findExamById(long examId) throws ExamNotFoundException {
        ModelMapper modelMapper = modelMapperProvider.get();
        ExamEntity examEntity = examRepository.findById(examId)
               .orElseThrow(() -> new ExamNotFoundException("Could not find exam with ID: " + examId));
        Hibernate.initialize(examEntity.getSubject());
        return modelMapper.map(examEntity, Exam.class);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Exam> findAllExams() {
        List<ExamEntity> examEntities = examRepository.findAll();
        examEntities.forEach(exam -> Hibernate.initialize(exam.getSubject()));
        return mapToExamList(examEntities);
    }

    @Override
    @Transactional
    public void deleteExam(long examId) throws ExamNotFoundException {
        if (!examRepository.existsById(examId)) {
            throw new ExamNotFoundException("Could not find exam with ID: " + examId);
        }
        examRepository.deleteById(examId);
    }

    private List<Exam> mapToExamList(List<ExamEntity> examEntities) {
        ModelMapper modelMapper = modelMapperProvider.get();
        return examEntities.stream()
               .map(entity -> modelMapper.map(entity, Exam.class))
               .collect(Collectors.toList());
    }
}