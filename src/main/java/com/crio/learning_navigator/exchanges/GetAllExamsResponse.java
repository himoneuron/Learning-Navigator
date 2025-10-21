package com.crio.learning_navigator.exchanges;
import java.util.List;

import com.crio.learning_navigator.dto.Exam;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class GetAllExamsResponse {
    private List<Exam> exams;
}