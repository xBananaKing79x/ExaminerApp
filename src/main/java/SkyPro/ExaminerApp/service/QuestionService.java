package SkyPro.ExaminerApp.service;

import skypro.examinerservice.domain.Question;

import java.util.Collection;

public interface QuestionService {
    Collection<Question> getQuestions(int amount);
    // Добавление вопроса
    Question add(String question, String answer);

    // Удаление вопроса
    void remove(Question question);

    // Получение всех вопросов
    Collection<Question> getAll();

    // Получение случайного вопроса
    Question getRandomQuestion();
}
