package com.crio.learning_navigator.repositoryServices;


import java.util.List;
import com.crio.learning_navigator.dto.Subject;
import com.crio.learning_navigator.exceptions.SubjectNotFoundException;
public interface SubjectRepositoryService {

    Subject createSubject(String subjectName);

    Subject findSubjectById(long subjectId) throws SubjectNotFoundException;

    List<Subject> findAllSubjects();

    void deleteSubject(long subjectId) throws SubjectNotFoundException;
}