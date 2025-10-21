package com.crio.learning_navigator;



import com.crio.learning_navigator.dto.Student;
import com.crio.learning_navigator.models.StudentEntity;
import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Scope;
import org.springframework.web.client.RestTemplate;


@SpringBootApplication
public class LearningNavigatorApplication {

	public static void main(String[] args) {
		SpringApplication.run(LearningNavigatorApplication.class, args);
	}

	@Bean
	public RestTemplate restTemplate() {
		return new RestTemplate();
	}

	@Bean
	public ModelMapper modelMapper() {
    ModelMapper modelMapper = new ModelMapper();

    // The configuration is correct and should stay here
    modelMapper.typeMap(StudentEntity.class, Student.class).addMappings(mapper -> {
        mapper.map(StudentEntity::getStudent_id, Student::setId);
		mapper.map(StudentEntity::getEnrolledSubjects, Student::setEnrolledSubjects);
		mapper.map(StudentEntity::getRegisteredExams, Student::setEnrolledExams);
    });

    return modelMapper;
	}

}


