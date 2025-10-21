package com.crio.learning_navigator.controllerTest.Student;

import org.springframework.http.MediaType;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import static org.mockito.ArgumentMatchers.any;
import java.util.Collections;
import com.crio.learning_navigator.dto.Student;
import com.crio.learning_navigator.exchanges.RegisterStudentRequest;
import com.crio.learning_navigator.services.StudentService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
public class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private StudentService studentService;

    @Autowired
     private ObjectMapper objectMapper;

     @Test
     public void testregisterStudent() throws Exception{
        RegisterStudentRequest request = new RegisterStudentRequest();
        request.setName("akash");
        Student student = new Student();
        student.setId(1L);
        student.setName("akash");
        student.setEnrolledSubjects(Collections.emptySet());
        student.setEnrolledExams(Collections.emptySet());
        
        Mockito.when(studentService.registerStudent(any())).thenReturn(student);
        mockMvc.perform(post("/students").contentType(MediaType.APPLICATION_JSON)
.content(objectMapper.writeValueAsString(request))).andExpect(status().isCreated())
.andExpect(jsonPath("$.id").value(1))
.andExpect(jsonPath("$.name").value("akash"))
.andExpect(jsonPath("$.enrolledSubjects").isEmpty())
.andExpect(jsonPath("$.registeredExams").isEmpty());
     }
}