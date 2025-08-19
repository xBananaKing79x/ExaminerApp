package SkyPro.ExaminerApp.Controllers;


import SkyPro.ExaminerApp.Domain.Question;
import SkyPro.ExaminerApp.service.JavaQuestionService;
import SkyPro.ExaminerApp.service.QuestionService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/exam/java")
public class JavaQuestionController {

    private final QuestionService QuestionService;

    public JavaQuestionController(QuestionService QuestionService) {
        this.QuestionService = QuestionService;
    }

    @GetMapping("/add")
    public Question addQuestion(@RequestParam String question, @RequestParam String answer) {
        return QuestionService.add(question, answer);
    }

    @GetMapping("/remove")
    public void removeQuestion(@RequestParam String question, @RequestParam String answer) {
        Question questionToRemove = new Question(question, answer);
        QuestionService.remove(questionToRemove);
    }

    @GetMapping
    public Collection<Question> getAllQuestions() {
        return QuestionService.getAll();
    }
}
