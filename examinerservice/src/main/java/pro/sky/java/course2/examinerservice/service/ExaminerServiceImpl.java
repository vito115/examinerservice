package pro.sky.java.course2.examinerservice.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import pro.sky.java.course2.examinerservice.domain.Question;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class ExaminerServiceImpl implements ExaminerService{

    private final QuestionService questionService;

    public ExaminerServiceImpl(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        int availableQuestions = questionService.getAll().size();

        if (amount > availableQuestions) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Запрошено " + amount + " вопросов, но доступно " + availableQuestions);
        }

        if (amount <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Количество вопросов должно быть положительным");
        }

        Set<Question> questions = new HashSet<>();
        while (questions.size() < amount) {
            Question randomQuestion = questionService.getRandomQuestion();
            questions.add(randomQuestion);
        }
        return questions;
    }
}
