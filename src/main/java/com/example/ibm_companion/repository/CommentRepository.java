package com.example.ibm_companion.repository;

import com.example.ibm_companion.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByCourseName(String courseName);
}