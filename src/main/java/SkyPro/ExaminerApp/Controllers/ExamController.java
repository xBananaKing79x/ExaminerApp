package SkyPro.ExaminerApp.Controllers;

import SkyPro.ExaminerApp.Domain.Question;
import SkyPro.ExaminerApp.service.ExaminerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import java.util.Collection;

@RestController
public class ExamController {

    private final ExaminerService examinerService;

    public ExamController(ExaminerService examinerService) {
        this.examinerService = examinerService;
    }

    @GetMapping("/exam/get")
    public Collection getQuestions(@RequestParam int amount) {
        return examinerService.getQuestions(amount);
    }
}
