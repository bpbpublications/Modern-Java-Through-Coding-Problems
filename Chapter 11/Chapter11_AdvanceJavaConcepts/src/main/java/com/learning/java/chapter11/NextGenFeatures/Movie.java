package com.learning.java.chapter11.NextGenFeatures;

import java.util.List;

/**
* Immutable record representing a Movie entity
*/
public record Movie(String title, List<String> genres, String director, double rating, int year) {}

