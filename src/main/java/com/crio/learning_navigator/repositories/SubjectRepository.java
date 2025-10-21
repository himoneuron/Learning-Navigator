package com.crio.learning_navigator.repositories;

import com.crio.learning_navigator.models.SubjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface SubjectRepository extends JpaRepository<SubjectEntity, Long> {
    
}