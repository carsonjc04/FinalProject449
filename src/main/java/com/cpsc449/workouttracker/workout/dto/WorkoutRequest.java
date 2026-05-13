package com.cpsc449.workouttracker.workout.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record WorkoutRequest(
        @NotBlank(message = "Exercise name is required")
        @Size(max = 120, message = "Exercise name must be at most 120 characters")
        String exerciseName,

        @Positive(message = "Duration minutes must be positive")
        Integer durationMinutes,

        @PositiveOrZero(message = "Sets must be zero or greater")
        Integer sets,

        @PositiveOrZero(message = "Reps must be zero or greater")
        Integer reps,

        @PositiveOrZero(message = "Weight must be zero or greater")
        Double weight,

        @NotNull(message = "Workout date is required")
        LocalDate workoutDate,

        @Size(max = 1000, message = "Notes must be at most 1000 characters")
        String notes
) {
}
