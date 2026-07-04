package com.example.ibm_companion.model;

import com.example.ibm_companion.IbmCompanionApplication;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Achievement {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    int achievementNo;
    @Column()
    int achievementId;
    @Column()
    String achievementName;
    @Column()
    String achievementMsg;
    @Column()
    int achievementProgress = 0;
    @Column()
    Boolean achievementCompleted = false;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id")
    private User user;

    public Achievement() {}
    public Achievement(int achievementId, String achievementName, String achievementMsg) {

        this.achievementId = achievementId;
        this.achievementName = achievementName;
        this.achievementMsg = achievementMsg;

    }
    public int getAchievementId() {
        return achievementId;
    }

    public User getUser() {
        return user;
    }

    public int getAchievementNo() {
        return achievementNo;
    }

    public void setAchievementNo(int achievementNo) {
        this.achievementNo = achievementNo;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getAchievementName() {
        return achievementName;
    }
    public String getAchievementMsg() {
        return achievementMsg;
    }
    public int getAchievementProgress() {
        return achievementProgress;
    }
    public Boolean getAchievementCompleted() {
        return achievementCompleted;
    }
    public void setAchievementName(String achievementName) {}
    public void setAchievementMsg(String achievementMsg) {}
    public void setAchievementProgress(int achievementProgress) {
        this.achievementProgress = achievementProgress;
    }
    public void setAchievementCompleted(Boolean achievementCompleted) {
        this.achievementCompleted = achievementCompleted;
    }
    public static void setCompleted(int achievementId) {
        for (Achievement item : IbmCompanionApplication.achievements) {
            if (item.getAchievementId() == achievementId) {
                item.setAchievementCompleted(true);

            }
        }
    }
    public void setAchievementId(int achievementId) {
        this.achievementId = achievementId;
    }

    @Override
    public String toString() {
        return "Achievement{" +
                "achievementNo=" + achievementNo +
                ", achievementId=" + achievementId +
                ", achievementName='" + achievementName + '\'' +
                ", achievementMsg='" + achievementMsg + '\'' +
                ", achievementProgress=" + achievementProgress +
                ", achievementCompleted=" + achievementCompleted +
                ", user=" + user +
                '}';
    }
}
