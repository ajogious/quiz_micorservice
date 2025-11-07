package com.quiz.quiz_app.controller;

import com.quiz.quiz_app.model.Question;
import com.quiz.quiz_app.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
@CrossOrigin(origins = "*")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

//    Add new question endpoint
    @PostMapping
    public ResponseEntity<Question> addQuestion(@RequestBody Question question) {
        Question saved = questionService.addQuestion(question);
        return ResponseEntity.ok(saved);
    }

//    Get all question endpoint
    @GetMapping
    public ResponseEntity<List<Question>> getAllQuestions() {
        List<Question> questions = questionService.getAllQuestions();
        return ResponseEntity.ok(questions);
    }

//    Get random questions
    @GetMapping("/random/{count}")
    public ResponseEntity<List<Question>> getRandomQuestions(@PathVariable int count) {
        List<Question> randomQuestions = questionService.getRandomQuestions(count);
        return ResponseEntity.ok(randomQuestions);
    }
}
