package com.quiz.quiz_app.service;

import com.quiz.quiz_app.model.Question;
import com.quiz.quiz_app.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepository questionRepository;

//    Add new question
    public Question addQuestion(Question question) {
        return questionRepository.save(question);
    }

//    Get all questions
    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }

//    Get random questions
    public List<Question> getRandomQuestions(int count) {
        List<Question> allQuestions = questionRepository.findAll();
        Collections.shuffle(allQuestions); // randomize orer
        if (count > allQuestions.size()) {
            count = allQuestions.size();
        }
        return allQuestions.subList(0, count);
    }
}
