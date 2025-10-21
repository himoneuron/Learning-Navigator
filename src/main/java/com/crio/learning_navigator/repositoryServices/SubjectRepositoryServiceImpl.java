package com.crio.learning_navigator.repositoryServices;

import jakarta.inject.Provider;
import jakarta.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;
import com.crio.learning_navigator.dto.Subject;
import com.crio.learning_navigator.exceptions.SubjectNotFoundException;
import com.crio.learning_navigator.models.SubjectEntity;
import com.crio.learning_navigator.repositories.SubjectRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SubjectRepositoryServiceImpl implements SubjectRepositoryService {

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private Provider<ModelMapper> modelMapperProvider;

    @Override
    @Transactional
    public Subject createSubject(String subjectName) {
        ModelMapper modelMapper = modelMapperProvider.get();
        SubjectEntity subjectEntity = new SubjectEntity();
        subjectEntity.setSubjectName(subjectName);
        subjectRepository.save(subjectEntity);

        Subject subject = modelMapper.map(subjectEntity, Subject.class);
        return subject;
    }

    @Override
    public Subject findSubjectById(long subjectId) throws SubjectNotFoundException {
        String message = "Could not find subject with ID: " + String.valueOf(subjectId);
        ModelMapper modelMapper = modelMapperProvider.get();

        SubjectEntity subjectEntity = subjectRepository.findById(subjectId).orElseThrow(() -> new SubjectNotFoundException(message));
        Subject subject = modelMapper.map(subjectEntity, Subject.class);
        return subject;
    }

    @Override
    public List<Subject> findAllSubjects() {
        List<SubjectEntity> subjectEntities = subjectRepository.findAll();
        List<Subject> subjects = mapToSubjectList(subjectEntities);
        return subjects;
    }

    @Override
    public void deleteSubject(long subjectId) throws SubjectNotFoundException {
        String message = "Could not find subject with ID: " + String.valueOf(subjectId);
        SubjectEntity subjectEntity = subjectRepository.findById(subjectId).orElseThrow(() -> new SubjectNotFoundException(message));
        subjectRepository.delete(subjectEntity);
    }

    private List<Subject> mapToSubjectList(List<SubjectEntity> subjectEntities) {
        List<Subject> subjects = new ArrayList<>();
        ModelMapper modelMapper = modelMapperProvider.get();

        for(SubjectEntity subjectEntity : subjectEntities) {
            Subject subject = modelMapper.map(subjectEntity, Subject.class);
            subjects.add(subject);
        }
        
        return subjects;
    }
    
}