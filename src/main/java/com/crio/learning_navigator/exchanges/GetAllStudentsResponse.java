package com.crio.learning_navigator.exchanges;

import java.util.List;
import com.crio.learning_navigator.dto.Student;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class GetAllStudentsResponse {
    private List<Student> students;
}