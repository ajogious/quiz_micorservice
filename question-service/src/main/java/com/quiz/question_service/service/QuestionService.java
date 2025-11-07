package com.quiz.question_service.service;

import com.quiz.question_service.model.Question;
import com.quiz.question_service.repository.QuestionRepository;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class QuestionService {

    final private QuestionRepository questionRepository;

    public QuestionService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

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
