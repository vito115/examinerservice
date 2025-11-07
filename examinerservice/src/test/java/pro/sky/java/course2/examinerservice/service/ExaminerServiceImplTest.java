package pro.sky.java.course2.examinerservice.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;
import pro.sky.java.course2.examinerservice.domain.Question;

import java.util.Collection;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExaminerServiceImplTest {

    @Mock
    private QuestionService questionService;

    @InjectMocks
    private ExaminerServiceImpl examinerService;

    private Question question1;
    private Question question2;
    private Question question3;
    private Question question4;
    private Question question5;
    private Question question6;

    @BeforeEach
    void setUp() {
        question1 = new Question("Что такое Java?", "Язык программирования");
        question2 = new Question("Что такое JVM?", "Виртуальная машина Java");
        question3 = new Question("Что такое Spring?", "Фреймворк");
        question4 = new Question("Что такое Maven?", "Инструмент сборки");
        question5 = new Question("Что такое ООП?", "Объектно-ориентированное программирование");
        question6 = new Question("Что такое коллекция в Java?", "Интерфейс для работы с наборами данных");
    }

    @Test
    void shouldReturnExactAmountOfQuestionsFromInitialSet() {
        when(questionService.getAll()).thenReturn(Set.of(question1, question2, question3, question4, question5, question6));
        when(questionService.getRandomQuestion())
                .thenReturn(question1)
                .thenReturn(question2)
                .thenReturn(question3);

        Collection<Question> result = examinerService.getQuestions(3);

        assertEquals(3, result.size());
        verify(questionService, times(3)).getRandomQuestion();
    }

    @Test
    void shouldReturnAllSixQuestionsWhenRequestedAmountIsSix() {
        when(questionService.getAll()).thenReturn(Set.of(question1, question2, question3, question4, question5, question6));
        when(questionService.getRandomQuestion())
                .thenReturn(question1).thenReturn(question2).thenReturn(question3)
                .thenReturn(question4).thenReturn(question5).thenReturn(question6);

        Collection<Question> result = examinerService.getQuestions(6);

        assertEquals(6, result.size());
        verify(questionService, times(6)).getRandomQuestion();
    }

    @Test
    void shouldThrowExceptionWhenRequestedAmountExceedsSixInitialQuestions() {
        when(questionService.getAll()).thenReturn(Set.of(question1, question2, question3, question4, question5, question6));

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> examinerService.getQuestions(7) // Запрашиваем 7, а есть только 6
        );

        assertEquals("400 BAD_REQUEST", exception.getStatusCode().toString());
    }

    @Test
    void shouldReturnUniqueQuestionsEvenWithRandomDuplicates() {
        when(questionService.getAll()).thenReturn(Set.of(question1, question2, question3));
        when(questionService.getRandomQuestion())
                .thenReturn(question1)
                .thenReturn(question1) // дубликат
                .thenReturn(question2)
                .thenReturn(question3);

        Collection<Question> result = examinerService.getQuestions(3);

        assertEquals(3, result.size());
        assertTrue(result.contains(question1));
        assertTrue(result.contains(question2));
        assertTrue(result.contains(question3));
        verify(questionService, times(4)).getRandomQuestion(); // 4 вызова из-за дубликата
    }

    @Test
    void shouldReturnSingleQuestionFromInitialSet() {
        when(questionService.getAll()).thenReturn(Set.of(question1, question2, question3, question4, question5, question6));
        when(questionService.getRandomQuestion()).thenReturn(question1);

        Collection<Question> result = examinerService.getQuestions(1);

        assertEquals(1, result.size());
        assertTrue(result.contains(question1));
        verify(questionService, times(1)).getRandomQuestion();
    }

    @Test
    void shouldHandleMaximumAvailableQuestions() {
        when(questionService.getAll()).thenReturn(Set.of(question1, question2, question3, question4, question5, question6));
        when(questionService.getRandomQuestion())
                .thenReturn(question1).thenReturn(question2).thenReturn(question3)
                .thenReturn(question4).thenReturn(question5).thenReturn(question6);

        Collection<Question> result = examinerService.getQuestions(6);

        assertEquals(6, result.size());
        // Проверяем что все 6 вопросов присутствуют (порядок не важен)
        assertTrue(result.contains(question1));
        assertTrue(result.contains(question2));
        assertTrue(result.contains(question3));
        assertTrue(result.contains(question4));
        assertTrue(result.contains(question5));
        assertTrue(result.contains(question6));
    }
}
