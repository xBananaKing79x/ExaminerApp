package SkyPro.ExaminerApp.service;

import SkyPro.ExaminerApp.Domain.Question;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collection;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;
class JavaQuestionServiceTest {

    private JavaQuestionService javaQuestionService;

    @BeforeEach
    void setUp() {
        javaQuestionService = new JavaQuestionService();
    }

    @Test
    void add_shouldAddQuestionAndReturnIt() {
        // Given
        String questionText = "What is Java?";
        String answer = "Programming language";

        // When
        Question result = javaQuestionService.add(questionText, answer);

        // Then
        assertNotNull(result);
        assertEquals(questionText, result.getQuestion());
        assertEquals(answer, result.getAnswer());
        assertTrue(javaQuestionService.getAll().contains(result));
    }

    @Test
    void remove_shouldRemoveQuestion() {
        // Given
        Question question = javaQuestionService.add("What is JVM?", "Java Virtual Machine");

        // When
        javaQuestionService.remove(question);

        // Then
        assertFalse(javaQuestionService.getAll().contains(question));
    }

    @Test
    void getAll_shouldReturnAllQuestions() {
        // Given
        javaQuestionService.add("Question 1", "Answer 1");
        javaQuestionService.add("Question 2", "Answer 2");

        // When
        Collection<Question> questions = javaQuestionService.getAll();

        // Then
        assertEquals(2, questions.size());
        assertTrue(questions.stream().anyMatch(q -> q.getQuestion().equals("Question 1")));
        assertTrue(questions.stream().anyMatch(q -> q.getQuestion().equals("Question 2")));
    }

    @Test
    void getRandomQuestion_shouldReturnRandomQuestion() {
        // Given
        javaQuestionService.add("Question 1", "Answer 1");
        javaQuestionService.add("Question 2", "Answer 2");
        javaQuestionService.add("Question 3", "Answer 3");

        // When & Then
        assertDoesNotThrow(() -> javaQuestionService.getRandomQuestion());
        assertNotNull(javaQuestionService.getRandomQuestion());
    }

    @Test
    void getRandomQuestion_shouldThrowExceptionWhenNoQuestions() {
        // Given empty service

        // When & Then
        assertThrows(NoSuchElementException.class, () -> javaQuestionService.getRandomQuestion());
    }
}
