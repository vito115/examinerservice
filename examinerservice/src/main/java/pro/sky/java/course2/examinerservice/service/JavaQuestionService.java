package pro.sky.java.course2.examinerservice.service;

import org.springframework.stereotype.Service;
import pro.sky.java.course2.examinerservice.domain.Question;

import java.util.*;

@Service
public class JavaQuestionService implements QuestionService{

    private final Set<Question> questions = new HashSet<>();
    private final Random random = new Random();

    // Начльные вопросы для тестирования
    public JavaQuestionService() {
        initDefaultQuestions();
    }

    private void initDefaultQuestions() {

        add("Что такое Java?", "Язык программирования");
        add("Что такое JVM?", "Виртуальная машина Java");
        add("Что такое Spring?", "Фреймворк");
        add("Что такое Maven?", "Инструмент сборки");
        add("Что такое ООП?", "Объектно-ориентированное программирование");
        add("Что такое коллекция в Java?", "Интерфейс для работы с наборами данных");
    }

    @Override
    public Question add(String question, String answer) {
        Question newQuestion = new Question(question, answer);
        questions.add(newQuestion);
        return newQuestion;
    }

    @Override
    public Question add(Question question) {
        questions.add(question);
        return question;
    }

    @Override
    public Question remove(Question question) {
        if (questions.remove(question)) {
            return question;
        }
        throw new NoSuchElementException("Вопрос не найден" + question);
    }

    @Override
    public Collection<Question> getAll() {
        return Collections.unmodifiableSet(questions);
    }

    @Override
    public Question getRandomQuestion() {
        if (questions.isEmpty()) {
            throw new NoSuchElementException("Нет подходящих вопросов");
        }

        int randomIndex = random.nextInt(questions.size());

        List<Question> questionList = new ArrayList<>(questions);

        return questionList.get(randomIndex);
    }
}
