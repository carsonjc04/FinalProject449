package com.cpsc449.workouttracker.workout;

import com.cpsc449.workouttracker.user.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "workout_sessions")
public class WorkoutSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 120)
    private String exerciseName;

    private Integer durationMinutes;

    private Integer sets;

    private Integer reps;

    private Double weight;

    @Column(nullable = false)
    private LocalDate workoutDate;

    @Column(length = 1000)
    private String notes;

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @Column(nullable = false)
    private Instant updatedAt = Instant.now();

    protected WorkoutSession() {
    }

    public WorkoutSession(
            User user,
            String exerciseName,
            Integer durationMinutes,
            Integer sets,
            Integer reps,
            Double weight,
            LocalDate workoutDate,
            String notes
    ) {
        this.user = user;
        this.exerciseName = exerciseName;
        this.durationMinutes = durationMinutes;
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;
        this.workoutDate = workoutDate;
        this.notes = notes;
    }

    @PreUpdate
    void touchUpdatedAt() {
        this.updatedAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public String getExerciseName() {
        return exerciseName;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public Integer getSets() {
        return sets;
    }

    public Integer getReps() {
        return reps;
    }

    public Double getWeight() {
        return weight;
    }

    public LocalDate getWorkoutDate() {
        return workoutDate;
    }

    public String getNotes() {
        return notes;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void updateFrom(
            String exerciseName,
            Integer durationMinutes,
            Integer sets,
            Integer reps,
            Double weight,
            LocalDate workoutDate,
            String notes
    ) {
        this.exerciseName = exerciseName;
        this.durationMinutes = durationMinutes;
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;
        this.workoutDate = workoutDate;
        this.notes = notes;
    }
}
