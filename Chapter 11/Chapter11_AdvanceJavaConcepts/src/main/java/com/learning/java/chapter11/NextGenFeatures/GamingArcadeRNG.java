package com.learning.java.chapter11.NextGenFeatures;

import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.random.RandomGenerator;
import java.util.random.RandomGeneratorFactory;
import java.util.stream.IntStream;

/**
 * Chapter 11: Advanced Java Concepts - NextGen Features
 * Demo: Gaming Arcade Simulation using Enhanced Random Number Generators
 *
 * Fixed: leaderboard now uses accumulated points (dice + spin) so output matches logic.
 */
public class GamingArcadeRNG {

    public static record Player(String name, int score) {}

    public static void main(String[] args) {

        // RNGs
        RandomGenerator defaultRng = RandomGenerator.getDefault(); // Standard RNG
        RandomGenerator l64Rng = RandomGeneratorFactory.of("L64X128MixRandom").create(); // High-quality RNG
        RandomGenerator splitRng = RandomGeneratorFactory.of("SplittableRandom").create(); // Parallel-safe RNG

        // Players
        List<String> playerNames = List.of("Ashvika", "Shreyansh", "Mihika");

        // central score store (accumulate across games)
        Map<String, Integer> scores = new HashMap<>();
        for (String name : playerNames) scores.put(name, 0);

        System.out.println("---- Welcome to the Java 17 Gaming Arcade ----\n");

        // Dice Rolling Game
        System.out.println("**** Dice Rolling Game ****");
        for (String name : playerNames) {
            int[] diceRolls = defaultRng.ints(3, 1, 7).toArray(); // 3 dice rolls between 1 and 6
            int total = IntStream.of(diceRolls).sum();
            // accumulate
            scores.put(name, scores.get(name) + total);
            System.out.printf("%s rolled: %s | Total points: %d%n",
                    name, arrayToString(diceRolls), total);
        }
        System.out.println();

        // Lottery Game using L64X128MixRandom (no points assigned in this example)
        System.out.println("**** Lottery Draw Game ****");
        for (String name : playerNames) {
            int[] lotteryNumbers = l64Rng.ints(5, 1, 50).toArray(); // 5 numbers between 1 and 49
            System.out.printf("%s lottery numbers: %s%n",
                    name, arrayToString(lotteryNumbers));
        }
        System.out.println();

        // Spin-the-Wheel Game using SplittableRandom (points awarded)
        System.out.println("**** Spin-the-Wheel Game ****");
        for (String name : playerNames) {
            int spin = splitRng.ints(1, 1, 101).findFirst().orElse(0); // random score between 1-100
            // accumulate spin into total score
            scores.put(name, scores.get(name) + spin);
            System.out.printf("%s spun the wheel: %d points%n", name, spin);
        }
        System.out.println();

        // Leaderboard - uses accumulated scores (dice + spin)
        System.out.println("**** Leaderboard ****");
        scores.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .forEach(e -> System.out.printf("%s -> %d points%n", e.getKey(), e.getValue()));

        System.out.println("\n---------- End of Arcade Session ----------");
    }

    private static String arrayToString(int[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i < arr.length - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}
