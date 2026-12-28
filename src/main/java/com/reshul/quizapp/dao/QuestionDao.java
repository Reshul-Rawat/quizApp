package com.reshul.quizapp.dao;

import com.reshul.quizapp.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionDao extends JpaRepository<Question, Integer> {
     List<Question> findByCategory(String category);
}
