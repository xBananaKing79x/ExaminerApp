package SkyPro.ExaminerApp.service;

import org.springframework.stereotype.Service;
import skypro.examinerservice.domain.Question;

import java.util.*;

@Service
public class JavaQuestionService implements QuestionService {

    private final Set<Question> questions = new HashSet<>();

    @Override
    public Collection<Question> getQuestions(int amount) {
        return List.of();
    }

    @Override
    public Question add(String question, String answer) {
        return null;
    }


    @Override
    public void remove(Question question) {
        questions.remove(question);
    }

    @Override
    public Collection<Question> getAll() {
        return new ArrayList<>(questions);
    }

    @Override
    public Question getRandomQuestion() {
        if (questions.isEmpty()) {
            throw new NoSuchElementException("No questions available");
        }
        List<Question> questionList = new ArrayList<>(questions);
        Random random = new Random();
        int randomIndex = random.nextInt(questionList.size());
        return questionList.get(randomIndex);
    }
}
