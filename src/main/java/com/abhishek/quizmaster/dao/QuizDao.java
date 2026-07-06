package com.abhishek.quizmaster.dao;

import com.abhishek.quizmaster.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizDao extends JpaRepository<Quiz,Integer> {
}
