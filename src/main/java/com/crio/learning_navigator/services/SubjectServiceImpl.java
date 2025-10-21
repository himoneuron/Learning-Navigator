package com.crio.learning_navigator.services;

import jakarta.transaction.Transactional;
import java.util.List;
import com.crio.learning_navigator.dto.Subject;
import com.crio.learning_navigator.exceptions.SubjectNotFoundException;
import com.crio.learning_navigator.exchanges.CreateSubjectRequest;
import com.crio.learning_navigator.repositoryServices.SubjectRepositoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class SubjectServiceImpl implements SubjectService {

    @Autowired
    private SubjectRepositoryService subjectRepositoryService;

    @Override
    @Transactional
    public Subject createSubject(CreateSubjectRequest createSubjectRequest) {
       return subjectRepositoryService.createSubject(createSubjectRequest.getSubjectName());
    }

    @Override
    public Subject findSubjectById(long subjectId) throws SubjectNotFoundException {
        Subject subject = subjectRepositoryService.findSubjectById(subjectId);
        return subject;
    }

    @Override
    public List<Subject> findAllSubjects() {
        List<Subject> subjects = subjectRepositoryService.findAllSubjects();
        return subjects;
    }

    @Override
    public void deleteSubject(long subjectId) throws SubjectNotFoundException {
       subjectRepositoryService.deleteSubject(subjectId);
    }
    
}
