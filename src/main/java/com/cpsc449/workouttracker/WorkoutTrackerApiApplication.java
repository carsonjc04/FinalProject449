package com.cpsc449.workouttracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;

@SpringBootApplication(exclude = UserDetailsServiceAutoConfiguration.class)
public class WorkoutTrackerApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(WorkoutTrackerApiApplication.class, args);
    }
}
