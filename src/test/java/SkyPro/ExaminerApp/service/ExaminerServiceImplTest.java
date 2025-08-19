package SkyPro.ExaminerApp.service;

import SkyPro.ExaminerApp.Domain.Question;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ExaminerServiceImplTest {

    private ExaminerServiceImpl examinerService;
    private QuestionService questionService;

    @BeforeEach
    void setUp() {
        questionService = mock(QuestionService.class);
        examinerService = new ExaminerServiceImpl(questionService);
    }

    @Test
    void getQuestions_shouldReturnRequestedAmountOfUniqueQuestions() {
        // Given
        int amount = 3;
        Collection<Question> allQuestions = new ArrayList<>();
        allQuestions.add(new Question("Question 1", "Answer 1"));
        allQuestions.add(new Question("Question 2", "Answer 2"));
        allQuestions.add(new Question("Question 3", "Answer 3"));
        allQuestions.add(new Question("Question 4", "Answer 4"));
        allQuestions.add(new Question("Question 5", "Answer 5"));

        when(questionService.getAll()).thenReturn(allQuestions);

        // When
        Collection result = examinerService.getQuestions(amount);

        // Then
        assertEquals(amount, result.size());
        // Проверяем, что все вопросы уникальны
        assertEquals(result.size(), result.stream().distinct().count());
    }

    @Test
    void getQuestions_shouldThrowExceptionWhenRequestedMoreThanAvailable() {
        // Given
        int amount = 5;
        Collection<Question> allQuestions = new ArrayList<>();
        allQuestions.add(new Question("Question 1", "Answer 1"));
        allQuestions.add(new Question("Question 2", "Answer 2"));

        when(questionService.getAll()).thenReturn(allQuestions);

        // When & Then
        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> examinerService.getQuestions(amount)
        );

        assertEquals("400 BAD_REQUEST", exception.getStatusCode().toString());
        assertNotNull(exception.getReason());
        assertTrue(exception.getReason().contains("Requested more questions than available"));
    }

    @Test
    void getQuestions_shouldReturnAllQuestionsWhenAmountEqualsAvailable() {
        // Given
        Collection<Question> allQuestions = new ArrayList<>();
        allQuestions.add(new Question("Question 1", "Answer 1"));
        allQuestions.add(new Question("Question 2", "Answer 2"));
        allQuestions.add(new Question("Question 3", "Answer 3"));

        when(questionService.getAll()).thenReturn(allQuestions);

        // When
        Collection result = examinerService.getQuestions(allQuestions.size());

        // Then
        assertEquals(allQuestions.size(), result.size());
    }
}
