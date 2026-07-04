package com.example.ibm_companion.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.time.Duration;

//@Table(name = "courses")
@Entity
public class Course {
    @Id
    @GeneratedValue()
    private Integer id;
    @Column(nullable = false)
    private String name;
    @Column()
    private String link;
    @Column(length = 1000)
    private String description;
    @Column()
    private Boolean complete;
    @Column()
    private Boolean enrolled;
    @Column()
    private String imgUrl;
    @Column()
    private int difficulty;
    @Column()
    private LocalDateTime startTime;
    @Column()
    private double progress;
    @Column()
    private double rating;
    @Column()
    private int duration;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }



    // Method to calculate progress based on elapsed time
    public double getProgress() {
        if (startTime == null ) {
            return 0;
        }

        // Calculate the total duration of the course in minutes
        long totalDurationInMinutes = duration;

        // Calculate the elapsed time in minutes from the start time to the current time
        long elapsedTimeInMinutes = Duration.between(startTime, LocalDateTime.now()).toMinutes();

        // Ensure that the elapsed time doesn't exceed the total duration
        if (elapsedTimeInMinutes > totalDurationInMinutes) {
            elapsedTimeInMinutes = totalDurationInMinutes;
        }

        // Calculate the progress as a percentage
        return ((double) elapsedTimeInMinutes / totalDurationInMinutes) * 100;
    }

    public void setProgress() {

        this.progress = getProgress();
    }


    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Course() {}

    public Course(String name, String link, String description) {
        this.name = name;
        this.link = link;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getLink() {
        return link;
    }

    public String getDescription() {
        return description;
    }

    public Boolean getComplete() {
        return complete;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public double getRating() {
        return rating;
    }

    public void setComplete() {
        this.complete = true;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public void setDifficulty(int difficulty) {
        this.difficulty = difficulty;
    }

    public void setStartTime() {
        this.startTime = LocalDateTime.now();
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    // Overridden toString method to return a formatted string representation of the course
    @Override
    public String toString() {
        return "Course [name=" + name + ", link=" + link + ", description=" + description +
                ", complete=" + complete + ", rating=" + rating + ", startTime=" + startTime +
                ", endTime= ]";}


}
