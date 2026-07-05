package com.abhishek.quizmaster.controller;

import com.abhishek.quizmaster.entity.Question;
import com.abhishek.quizmaster.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/question")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    @GetMapping("allquestions")
    public List<Question> getallquestions(){

        return questionService.getallquestions();

    }
    @GetMapping("category/{category}")
    public List<Question> getQuestionByCategory(@PathVariable String category){

        return questionService.getQuestionByCategory(category);

    }
    @PostMapping("add")
    public String addQuestion(@RequestBody Question question){
        return questionService.addQuestion(question);
    }

}
