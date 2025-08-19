package SkyPro.ExaminerApp.service;


import SkyPro.ExaminerApp.Domain.Question;

import java.util.Collection;

public interface ExaminerService {
    Collection<Question> getQuestions(int amount);
}
