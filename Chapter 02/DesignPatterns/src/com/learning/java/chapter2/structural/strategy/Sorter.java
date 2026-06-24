package com.learning.java.chapter2.structural.strategy;
//Context Class
public class Sorter {
    private SortingStrategy strategy;

    public Sorter(SortingStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(SortingStrategy strategy) {
        this.strategy = strategy;
    }

    public void sortArray(int[] numbers) {
        strategy.sort(numbers);
        System.out.println(java.util.Arrays.toString(numbers));
    }
}
