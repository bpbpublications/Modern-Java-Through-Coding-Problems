package com.learning.java.chapter2.structural.strategy;

public class RunSorting {
    public static void main(String[] args) 
    {
        int[] data = {5, 3, 8, 6, 2};

        Sorter sorter = new Sorter(new BubbleSort());
        sorter.sortArray(data);

        // Change strategy at runtime
        sorter.setStrategy(new QuickSort());
        sorter.sortArray(data);
    }
}
