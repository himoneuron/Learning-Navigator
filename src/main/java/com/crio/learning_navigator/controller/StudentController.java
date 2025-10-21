package com.crio.learning_navigator.controller;


import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
//import com.crio.learning_navigator.dto.EnrollmentRequest;
import com.crio.learning_navigator.dto.Student;
import com.crio.learning_navigator.exceptions.ExamNotFoundException;
import com.crio.learning_navigator.exceptions.StudentNotFoundException;
import com.crio.learning_navigator.exceptions.SubjectNotEnrolledException;
import com.crio.learning_navigator.exceptions.SubjectNotFoundException;
//import com.crio.learning_navigator.exchanges.GetAllStudentsResponse;
import com.crio.learning_navigator.exchanges.RegisterStudentRequest;
import com.crio.learning_navigator.services.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(StudentController.STUDENT_API_ENDPOINT)
public class StudentController {
    public static final String STUDENT_API_ENDPOINT = "/students";

    @Autowired
    private StudentService studentService;

    @PostMapping
    public ResponseEntity<Student> registerStudent(@Valid @RequestBody RegisterStudentRequest registerStudentRequest) {
        Student student = studentService.registerStudent(registerStudentRequest);
         
        // Build the URI for the new resource
         URI location = ServletUriComponentsBuilder
         .fromCurrentRequest() // Gets the base path /students
         .path("/{id}")        // Appends /{id} to the path
         .buildAndExpand(student.getId()) // Replaces {id} with the new student's ID
         .toUri();
         return ResponseEntity.created(location).body(student);
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<Student> getStudentById(@PathVariable(value = "studentId") long studentId) throws StudentNotFoundException {
        Student student = studentService.findStudentById(studentId);
        return ResponseEntity.ok().body(student);
    }

    @PostMapping("/{studentId}/subjects/{subjectId}")
    public ResponseEntity<Student> enrollStudentInSubject(
            @PathVariable long studentId,@PathVariable long subjectId) 
            throws StudentNotFoundException, SubjectNotFoundException {
        Student updatedStudent = studentService.enrollStudentInSubject(studentId, subjectId);
        return ResponseEntity.ok(updatedStudent);
    }


    @PostMapping("/{studentId}/exams/{examId}")
    public ResponseEntity<Student> registerStudentForExam(@PathVariable long studentId, @PathVariable long examId) throws StudentNotFoundException, ExamNotFoundException, SubjectNotEnrolledException {
        Student student = studentService.registerStudentForExam(studentId, examId);
        return ResponseEntity.ok().body(student);
    }


    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentService.findAllStudents();
        return ResponseEntity.ok().body(students);
    }

    @DeleteMapping("/{studentId}")
    public ResponseEntity<String> deregisterStudent(@PathVariable long studentId) throws StudentNotFoundException {
        String message = "Successfully deleted student with ID: " + String.valueOf(studentId);
        studentService.deregisterStudent(studentId);
        return ResponseEntity.ok().body(message);
    }
}