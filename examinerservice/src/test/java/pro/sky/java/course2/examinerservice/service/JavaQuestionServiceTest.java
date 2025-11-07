package pro.sky.java.course2.examinerservice.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import pro.sky.java.course2.examinerservice.domain.Question;

import java.util.Collection;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)

class JavaQuestionServiceTest {

    private JavaQuestionService javaQuestionService;

    private static final String NEW_QUESTION_TEXT = "Что такое Docker?";
    private static final String NEW_ANSWER_TEXT = "Платформа для контейнеризации";
    private static final String EXISTING_QUESTION_TEXT = "Что такое Java?";
    private static final String EXISTING_ANSWER_TEXT = "Язык программирования";

    @BeforeEach
    void setUp() {
        javaQuestionService = new JavaQuestionService();
    }

    @Test
    void shouldContainInitialQuestionsWhenServiceCreated() {
        Collection<Question> result = javaQuestionService.getAll();

        assertNotNull(result);
        assertFalse(result.isEmpty());
        assertEquals(6, result.size());
    }

    @Test
    void shouldAddNewQuestionWhenServiceAlreadyHasInitialQuestions() {
        int initialSize = javaQuestionService.getAll().size();

        Question result = javaQuestionService.add(NEW_QUESTION_TEXT, NEW_ANSWER_TEXT);

        assertEquals(NEW_QUESTION_TEXT, result.getQuestion());
        assertEquals(NEW_ANSWER_TEXT, result.getAnswer());
        assertEquals(initialSize + 1, javaQuestionService.getAll().size());
        assertTrue(javaQuestionService.getAll().contains(result));
    }

    @Test
    void shouldReturnRandomQuestionFromInitialQuestions() {
        Question result = javaQuestionService.getRandomQuestion();

        assertNotNull(result);
        assertNotNull(result.getQuestion());
        assertNotNull(result.getAnswer());
        assertTrue(javaQuestionService.getAll().contains(result));
    }

    @Test
    void shouldRemoveExistingQuestionFromInitialQuestions() {
        Question questionToRemove = javaQuestionService.getAll().iterator().next();
        int initialSize = javaQuestionService.getAll().size();

        Question result = javaQuestionService.remove(questionToRemove);

        assertEquals(questionToRemove, result);
        assertEquals(initialSize - 1, javaQuestionService.getAll().size());
        assertFalse(javaQuestionService.getAll().contains(questionToRemove));
    }

    @Test
    void shouldThrowExceptionWhenRemovingNonExistingQuestion() {
        Question nonExistingQuestion = new Question("Несуществующий вопрос", "Ответ");

        assertThrows(NoSuchElementException.class,
                () -> javaQuestionService.remove(nonExistingQuestion));
    }

    @Test
    void shouldNotAddDuplicateQuestionWhenSameQuestionAndAnswerAdded() {
        int initialSize = javaQuestionService.getAll().size();

        Question result1 = javaQuestionService.add(NEW_QUESTION_TEXT, NEW_ANSWER_TEXT);
        Question result2 = javaQuestionService.add(NEW_QUESTION_TEXT, NEW_ANSWER_TEXT);

        assertEquals(result1, result2);
        assertEquals(initialSize + 1, javaQuestionService.getAll().size());
    }

    @Test
    void shouldReturnDifferentRandomQuestionsOnMultipleCalls() {
        Question result1 = javaQuestionService.getRandomQuestion();
        Question result2 = javaQuestionService.getRandomQuestion();
        Question result3 = javaQuestionService.getRandomQuestion();

        assertNotNull(result1);
        assertNotNull(result2);
        assertNotNull(result3);
        assertTrue(javaQuestionService.getAll().contains(result1));
        assertTrue(javaQuestionService.getAll().contains(result2));
        assertTrue(javaQuestionService.getAll().contains(result3));
    }

    @Test
    void shouldAddQuestionObjectToExistingInitialQuestions() {
        int initialSize = javaQuestionService.getAll().size();
        Question newQuestion = new Question(NEW_QUESTION_TEXT, NEW_ANSWER_TEXT);

        Question result = javaQuestionService.add(newQuestion);

        assertEquals(newQuestion, result);
        assertEquals(initialSize + 1, javaQuestionService.getAll().size());
        assertTrue(javaQuestionService.getAll().contains(newQuestion));
    }
}
