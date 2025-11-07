package com.quiz.quiz_app.service;

import com.quiz.quiz_app.dto.QuizSubmission;
import com.quiz.quiz_app.model.Question;
import com.quiz.quiz_app.model.QuizAttempt;
import com.quiz.quiz_app.repository.QuestionRepository;
import com.quiz.quiz_app.repository.QuizAttemptRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private QuizAttemptRepository quizAttemptRepository;

    public int submitQuiz(QuizSubmission submission) {
        int score = 0;

        for (Long questionId : submission.getAnswers().keySet()) {
            Optional<Question> questionOpt = questionRepository.findById(questionId);
        if(questionOpt.isPresent()) {
            Question question = questionOpt.get();
            String correct = question.getCorrectAnswer().trim().toLowerCase();
            String selected = submission.getAnswers().get(questionId).trim().toLowerCase();

            if (selected.equals(correct)) {
                score++;
            }
        }
        }
//            Save the quiz attempt
            QuizAttempt attempt = new QuizAttempt();
            attempt.setUserName(submission.getUserName());
            attempt.setScore(score);
            quizAttemptRepository.save(attempt);

            return score;

    }
}
