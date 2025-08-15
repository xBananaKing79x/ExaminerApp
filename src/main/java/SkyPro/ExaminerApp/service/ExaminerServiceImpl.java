package SkyPro.ExaminerApp.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import skypro.examinerservice.domain.Question;

import java.util.*;

@Service
public class ExaminerServiceImpl implements ExaminerService {

    private final QuestionService questionService;

    public ExaminerServiceImpl(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        // Получаем все доступные вопросы
        Collection<Question> allQuestions = questionService.getAll();

        // Проверяем, что запрошено не больше вопросов, чем есть
        if (amount > allQuestions.size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Requested more questions than available. Available: " + allQuestions.size() + ", Requested: " + amount);
        }

        // Создаем список для хранения уникальных случайных вопросов

        return getQuestions(amount, allQuestions);
    }

    private static Set<Question> getQuestions(int amount, Collection<Question> allQuestions) {
        Set<Question> uniqueQuestions = new HashSet<>();
        List<Question> allQuestionsList = new ArrayList<>(allQuestions);

        // Генератор случайных чисел
        Random random = new Random();

        // Заполняем коллекцию случайными уникальными вопросами
        while (uniqueQuestions.size() < amount) {
            int randomIndex = random.nextInt(allQuestionsList.size());
            Question randomQuestion = allQuestionsList.get(randomIndex);
            uniqueQuestions.add(randomQuestion);
        }
        return uniqueQuestions;
    }
}
