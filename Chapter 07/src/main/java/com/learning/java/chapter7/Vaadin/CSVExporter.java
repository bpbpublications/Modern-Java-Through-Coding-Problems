package com.learning.java.chapter7.Vaadin;

import java.io.FileWriter;
import java.io.IOException;

public class CSVExporter {
    public static void exportWorkouts(String filePath, Iterable<Workout> workouts) throws IOException {
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write("ID,Activity,Duration,Calories,Date\n");
            for (Workout w : workouts) {
                writer.write(String.format("%d,%s,%d,%d,%s\n",
                        w.getId(), w.getActivity(), w.getDuration(),
                        w.getCalories(), w.getDate()));
            }
        }
    }
}
