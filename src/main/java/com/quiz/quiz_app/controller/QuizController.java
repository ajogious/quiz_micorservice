package com.quiz.quiz_app.controller;

import com.quiz.quiz_app.dto.QuizSubmission;
import com.quiz.quiz_app.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/quiz")
@CrossOrigin(origins = "*")
public class QuizController {

    @Autowired
    private QuizService quizService;

    @PostMapping("/submit")
    public ResponseEntity<String> submit(@RequestBody QuizSubmission submission) {
        int score = quizService.submitQuiz(submission);
        return ResponseEntity.ok("You scored " + score + " points!");
    }
}
