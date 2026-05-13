package com.cpsc449.workouttracker.workout;

import com.cpsc449.workouttracker.exception.ForbiddenException;
import com.cpsc449.workouttracker.exception.ResourceNotFoundException;
import com.cpsc449.workouttracker.user.User;
import com.cpsc449.workouttracker.user.UserRepository;
import com.cpsc449.workouttracker.workout.dto.WorkoutRequest;
import com.cpsc449.workouttracker.workout.dto.WorkoutResponse;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class WorkoutService {

    private final WorkoutSessionRepository workoutRepository;
    private final UserRepository userRepository;

    public WorkoutService(WorkoutSessionRepository workoutRepository, UserRepository userRepository) {
        this.workoutRepository = workoutRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public WorkoutResponse create(Long userId, WorkoutRequest request) {
        User user = userRepository.getReferenceById(userId);
        WorkoutSession workout = new WorkoutSession(
                user,
                request.exerciseName().trim(),
                request.durationMinutes(),
                request.sets(),
                request.reps(),
                request.weight(),
                request.workoutDate(),
                trimOrNull(request.notes())
        );

        return WorkoutResponse.from(workoutRepository.save(workout));
    }

    @Transactional(readOnly = true)
    public List<WorkoutResponse> findAllForUser(Long userId) {
        return workoutRepository.findAllByUserIdOrderByWorkoutDateDescIdDesc(userId)
                .stream()
                .map(WorkoutResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public WorkoutResponse findOneForUser(Long userId, Long workoutId) {
        return WorkoutResponse.from(findOwnedWorkout(userId, workoutId));
    }

    @Transactional
    public WorkoutResponse update(Long userId, Long workoutId, WorkoutRequest request) {
        WorkoutSession workout = findOwnedWorkout(userId, workoutId);
        workout.updateFrom(
                request.exerciseName().trim(),
                request.durationMinutes(),
                request.sets(),
                request.reps(),
                request.weight(),
                request.workoutDate(),
                trimOrNull(request.notes())
        );

        return WorkoutResponse.from(workout);
    }

    @Transactional
    public void delete(Long userId, Long workoutId) {
        WorkoutSession workout = findOwnedWorkout(userId, workoutId);
        workoutRepository.delete(workout);
    }

    private WorkoutSession findOwnedWorkout(Long userId, Long workoutId) {
        WorkoutSession workout = workoutRepository.findById(workoutId)
                .orElseThrow(() -> new ResourceNotFoundException("Workout with id " + workoutId + " not found"));

        if (!workout.getUser().getId().equals(userId)) {
            throw new ForbiddenException("You do not own workout with id " + workoutId);
        }

        return workout;
    }

    private String trimOrNull(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }
}
