package com.learning.java.chapter7.Vaadin;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class WorkoutService {
    private final List<Workout> workouts = new ArrayList<>();
    private final AtomicInteger idGen = new AtomicInteger(1);

    public Workout addWorkout(String activity, int duration, int calories, LocalDate date) {
        Workout w = new Workout(idGen.getAndIncrement(), activity, duration, calories, date);
        workouts.add(w);
        return w;
    }

    public List<Workout> getAll() {
        return workouts;
    }

    public void deleteWorkout(Workout workout) {
        workouts.remove(workout);
    }
}

