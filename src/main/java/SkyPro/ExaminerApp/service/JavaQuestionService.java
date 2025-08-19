package SkyPro.ExaminerApp.service;

import SkyPro.ExaminerApp.Domain.Question;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class JavaQuestionService implements QuestionService {

    private final Set<Question> questions = new HashSet<>();
    private final Random random = new Random();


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
        int randomIndex = random.nextInt(questionList.size());
        return questionList.get(randomIndex);
    }
}
