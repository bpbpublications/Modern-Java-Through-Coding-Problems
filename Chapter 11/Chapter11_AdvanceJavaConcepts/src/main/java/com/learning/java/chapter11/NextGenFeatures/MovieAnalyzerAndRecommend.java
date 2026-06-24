package com.learning.java.chapter11.NextGenFeatures;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

public class MovieAnalyzerAndRecommend {

 // --- Data generation ----------------------------------------------------
 private static List<Movie> generateMovies(int count) {
     List<String> genresList = List.of("Action", "Drama", "Comedy", "Sci-Fi", "Horror", "Romance", "Thriller");
     List<String> directors = List.of("Nolan", "Spielberg", "Tarantino", "Villeneuve", "Anderson", "Cameron", "Fincher");

     Random rnd = ThreadLocalRandom.current();
     List<Movie> movies = new ArrayList<>();

     for (int i = 1; i <= count; i++) {
         int year = 1980 + rnd.nextInt(46);
         double rating = Math.round((5 + rnd.nextDouble() * 5) * 10) / 10.0;
         String director = directors.get(rnd.nextInt(directors.size()));
         List<String> genres = rnd.ints(1 + rnd.nextInt(3), 0, genresList.size())
                 .mapToObj(genresList::get)
                 .distinct()
                 .toList();

         movies.add(new Movie("Movie " + i, genres, director, rating, year));
     }
     return movies;
 }

 // --- Stream operations ----------------------------------------------------

 // 1. Filter by rating and year
 private static List<Movie> filterByRatingAndYear(List<Movie> movies, double minRating, int sinceYear) {
     return movies.stream()
             .filter(m -> m.rating() >= minRating && m.year() >= sinceYear)
             .toList();
 }

 // 2. Distinct directors by genre
 private static List<String> distinctDirectorsByGenre(List<Movie> movies, String genre) {
     return movies.stream()
             .filter(m -> m.genres().contains(genre))
             .map(Movie::director)
             .distinct()
             .toList();
 }

 // 3. Average rating per genre
 private static Map<String, Double> averageRatingPerGenre(List<Movie> movies) {
     return movies.stream()
             .flatMap(m -> m.genres().stream().map(g -> Map.entry(g, m.rating())))
             .collect(Collectors.groupingBy(Map.Entry::getKey, Collectors.averagingDouble(Map.Entry::getValue)));
 }

 // 4. Top N movies per genre (simple inline collector)
 private static Map<String, List<Movie>> topNMoviesPerGenre(List<Movie> movies, int n) {
     return movies.stream()
             .flatMap(m -> m.genres().stream().map(g -> Map.entry(g, m)))
             .collect(Collectors.groupingBy(
                     Map.Entry::getKey,
                     Collectors.collectingAndThen(
                             Collectors.mapping(Map.Entry::getValue, Collectors.toList()),
                             list -> list.stream()
                                     .sorted(Comparator.comparing(Movie::rating).reversed())
                                     .limit(n)
                                     .toList()
                     )
             ));
 }

 // 5. Best movie per genre using reduce
 private static Map<String, Movie> bestMoviePerGenre(List<Movie> movies) {
     return movies.stream()
             .flatMap(m -> m.genres().stream().map(g -> Map.entry(g, m)))
             .collect(Collectors.groupingBy(
                     Map.Entry::getKey,
                     Collectors.mapping(Map.Entry::getValue,
                             Collectors.reducing((m1, m2) -> m1.rating() >= m2.rating() ? m1 : m2))
             ))
             .entrySet().stream()
             .filter(e -> e.getValue().isPresent())
             .collect(Collectors.toMap(Map.Entry::getKey, e -> e.getValue().get()));
 }
 
//--- Recommendation ------------------------------------------------------
private static List<Movie> recommendMovies(List<Movie> movies, List<String> preferredGenres, int topN, double minRating) {
	return movies.stream()
				.filter(m -> m.rating() >= minRating)
				.filter(m -> m.genres().stream().anyMatch(preferredGenres::contains))
				.sorted(Comparator.comparing(Movie::rating).reversed())
				.limit(topN)
				.toList();
}

 // 6. Compare sequential vs parallel performance
 private static void compareParallelPerformance(List<Movie> movies) {
	 System.out.println("------- Performance Comparison -------");
	 long start = System.nanoTime();
     double seqAvg = movies.stream()
             .mapToDouble(Movie::rating)
             .average().orElse(0);
     long seqTime = (System.nanoTime() - start) / 1_000_000;

     start = System.nanoTime();
     double parAvg = movies.parallelStream()
             .mapToDouble(Movie::rating)
             .average().orElse(0);
     long parTime = (System.nanoTime() - start) / 1_000_000;

     
     System.out.printf("%-12s | %-10s | %-8s%n", "Stream Type", "Avg Rating", "Time(ms)");
     System.out.println("------------|------------|---------");
     System.out.printf("%-12s | %-10.2f | %-8d%n", "Sequential", seqAvg, seqTime);
     System.out.printf("%-12s | %-10.2f | %-8d%n", "Parallel", parAvg, parTime);
 }

 // --- Main -----------------------------------------------------------------
 public static void main(String[] args) {
     List<Movie> movies = generateMovies(10_000);

     // 1. Filter
     List<Movie> filtered = filterByRatingAndYear(movies, 8.0, 2010);
     System.out.println("Total movies: " + movies.size()+ " ; Movies rated >= 8.0 & since 2010: " + filtered.size());

     // 2. Distinct directors
     System.out.println("Sci-Fi directors: " + distinctDirectorsByGenre(movies, "Sci-Fi"));

     // 3. Average rating per genre
     System.out.println("Average rating per genre:");
     averageRatingPerGenre(movies).forEach((g, a) -> System.out.printf("  %s -> %.2f%n", g, a));

     // 4. Top 3 per genre
     System.out.println("Top 3 movies per genre:");
     topNMoviesPerGenre(movies, 3).forEach((g, list) ->
             System.out.printf("  %s: %s%n", g, list.stream().map(Movie::title).toList()));

     // 5. Best per genre
     System.out.println("Best movie per genre:");
     bestMoviePerGenre(movies).forEach((g, m) ->
             System.out.printf("  %s -> %s (%.1f)%n", g, m.title(), m.rating()));

     // 6. Performance comparison
     compareParallelPerformance(movies);
     
     // --- Recommendations --------------------------------------------------
     System.out.println("-------- Movie Recommendations --------");
     List<String> userGenres = List.of("Sci-Fi", "Action");
     List<Movie> recommended = recommendMovies(movies, userGenres, 3, 8.0);
     recommended.forEach(m -> System.out.printf(" %s (%.1f) - %s%n", m.title(), m.rating(), m.genres()));
 }
}
