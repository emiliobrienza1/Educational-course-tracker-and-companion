package com.example.ibm_companion.repository;

import com.example.ibm_companion.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;



import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
// Repository interface for handling database operations related to Course entities
public interface CourseRepository extends JpaRepository<Course, Integer> {
    List<Course> findByUserId(Integer userId);
    List<Course> findByName(String name) ;
    // Find a course by name and user ID (to ensure a user-specific course search)
    Optional<Course> findByNameAndUserId(String name, Integer userId);

}
