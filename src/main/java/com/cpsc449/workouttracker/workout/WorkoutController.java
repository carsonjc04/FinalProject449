package com.cpsc449.workouttracker.workout;

import com.cpsc449.workouttracker.security.AuthenticatedUser;
import com.cpsc449.workouttracker.workout.dto.WorkoutRequest;
import com.cpsc449.workouttracker.workout.dto.WorkoutResponse;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/workouts")
public class WorkoutController {

    private final WorkoutService workoutService;

    public WorkoutController(WorkoutService workoutService) {
        this.workoutService = workoutService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public WorkoutResponse create(
            @AuthenticationPrincipal AuthenticatedUser currentUser,
            @Valid @RequestBody WorkoutRequest request
    ) {
        return workoutService.create(currentUser.id(), request);
    }

    @GetMapping
    public List<WorkoutResponse> findAll(@AuthenticationPrincipal AuthenticatedUser currentUser) {
        return workoutService.findAllForUser(currentUser.id());
    }

    @GetMapping("/{id}")
    public WorkoutResponse findOne(
            @AuthenticationPrincipal AuthenticatedUser currentUser,
            @PathVariable Long id
    ) {
        return workoutService.findOneForUser(currentUser.id(), id);
    }

    @PutMapping("/{id}")
    public WorkoutResponse update(
            @AuthenticationPrincipal AuthenticatedUser currentUser,
            @PathVariable Long id,
            @Valid @RequestBody WorkoutRequest request
    ) {
        return workoutService.update(currentUser.id(), id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(
            @AuthenticationPrincipal AuthenticatedUser currentUser,
            @PathVariable Long id
    ) {
        workoutService.delete(currentUser.id(), id);
    }
}
