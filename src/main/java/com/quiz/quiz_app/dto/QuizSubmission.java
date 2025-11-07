package com.quiz.quiz_app.dto;

import lombok.Data;

import java.util.Map;

@Data
public class QuizSubmission {

private String userName;

// questionId: selectedAnswer
private Map<Long, String> answers;
}
