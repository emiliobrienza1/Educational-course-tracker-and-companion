package com.example.ibm_companion.repository;

import com.example.ibm_companion.model.Achievement;
import com.example.ibm_companion.model.Course;
import com.example.ibm_companion.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AchievementRepository extends JpaRepository<Achievement, Integer> {
    List<Achievement> findByUserId(Integer userId);
    List<Achievement> findByAchievementName(String achievementName) ;
    Optional<Achievement> findByAchievementNameAndUserId(String achievementName, Integer userId);
    boolean existsByAchievementIdAndUser(int achievementId, User user);

    Optional<Achievement> findByAchievementId(int id);
}
