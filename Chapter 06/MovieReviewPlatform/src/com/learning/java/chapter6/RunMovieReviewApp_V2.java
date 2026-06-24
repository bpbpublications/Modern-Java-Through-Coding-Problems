/**
 * Chapter 6: Database connectivity with JDBC, NoSQL, ORM, Cloud - Movie Review Platform
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 */
package com.learning.java.chapter6;

import java.time.LocalDate;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class RunMovieReviewApp_V2 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration().configure();
        try (SessionFactory sessionFactory = cfg.buildSessionFactory();
             Session session = sessionFactory.openSession()) 
        {
            session.beginTransaction();

            // Fetch existing users and movies
            User user1 = session.get(User.class, 1);
            User user2 = session.get(User.class, 2);

            Movie movie1 = session.get(Movie.class, 1);
            Movie movie2 = session.get(Movie.class, 2);

            // Add reviews
            Review r1 = new Review(9, "Amazing sci-fi!", LocalDate.now(), user1, movie1);
            Review r2 = new Review(8, "Incredible story!", LocalDate.now(), user2, movie1);
            Review r3 = new Review(10, "Masterpiece", LocalDate.now(), user2, movie2);

            session.persist(r1);
            session.persist(r2);
            session.persist(r3);

            session.getTransaction().commit();

            // ---------- Fetch all reviews by user2 ----------
            session.beginTransaction();
            Query<Review> reviewsByUser = session.createQuery(
                    "from Review where user.id = :userId", Review.class);
            reviewsByUser.setParameter("userId", user2.getId());
            List<Review> userReviews = reviewsByUser.getResultList();

            System.out.println("\nReviews by " + user2.getUsername() + ":");
            for (Review review : userReviews) {
                System.out.printf("Movie: %s, Rating: %d, Comment: %s\n",
                        review.getMovie().getTitle(),
                        review.getRating(),
                        review.getComment());
            }

            // ---------- Average rating for a movie ----------
            Query<Double> avgRatingQuery = session.createQuery(
                    "select avg(r.rating) from Review r where r.movie.id = :movieId", Double.class);
            avgRatingQuery.setParameter("movieId", movie1.getId());
            Double avgRating = avgRatingQuery.getSingleResult();
            System.out.println("\nAverage rating for " + movie1.getTitle() + ": " + avgRating);

            // ---------- Criteria API: Top-rated movies ----------
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<Object[]> cq = cb.createQuery(Object[].class);
            Root<Review> reviewRoot = cq.from(Review.class);

            cq.multiselect(reviewRoot.get("movie"), cb.avg(reviewRoot.get("rating")))
              .groupBy(reviewRoot.get("movie"))
              .orderBy(cb.desc(cb.avg(reviewRoot.get("rating"))));

            List<Object[]> topMovies = session.createQuery(cq).getResultList();

            System.out.println("\nTop Rated Movies:");
            for (Object[] row : topMovies) {
                Movie movie = (Movie) row[0];
                Double avg = (Double) row[1];
                System.out.printf("%s — Avg Rating: %.2f\n", movie.getTitle(), avg);
            }

            session.getTransaction().commit();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
