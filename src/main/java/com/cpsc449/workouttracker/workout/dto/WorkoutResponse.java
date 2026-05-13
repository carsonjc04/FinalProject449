package com.cpsc449.workouttracker.workout.dto;

import com.cpsc449.workouttracker.workout.WorkoutSession;
import java.time.Instant;
import java.time.LocalDate;

public record WorkoutResponse(
        Long id,
        String exerciseName,
        Integer durationMinutes,
        Integer sets,
        Integer reps,
        Double weight,
        LocalDate workoutDate,
        String notes,
        Instant createdAt,
        Instant updatedAt
) {

    public static WorkoutResponse from(WorkoutSession workout) {
        return new WorkoutResponse(
                workout.getId(),
                workout.getExerciseName(),
                workout.getDurationMinutes(),
                workout.getSets(),
                workout.getReps(),
                workout.getWeight(),
                workout.getWorkoutDate(),
                workout.getNotes(),
                workout.getCreatedAt(),
                workout.getUpdatedAt()
        );
    }
}
