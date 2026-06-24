package com.learning.java.chapter7.Vaadin;


import java.time.LocalDate;

public class Workout {
    private final int id;
    private String activity;
    private int duration; // in minutes
    private int calories;
    private LocalDate date;

    public Workout(int id, String activity, int duration, int calories, LocalDate date) {
        this.id = id;
        this.activity = activity;
        this.duration = duration;
        this.calories = calories;
        this.date = date;
    }

    public int getId() { return id; }
    public String getActivity() { return activity; }
    public void setActivity(String activity) { this.activity = activity; }
    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }
    public int getCalories() { return calories; }
    public void setCalories(int calories) { this.calories = calories; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
}
