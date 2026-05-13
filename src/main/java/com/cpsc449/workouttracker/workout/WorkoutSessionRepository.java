package com.cpsc449.workouttracker.workout;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkoutSessionRepository extends JpaRepository<WorkoutSession, Long> {

    List<WorkoutSession> findAllByUserIdOrderByWorkoutDateDescIdDesc(Long userId);
}
