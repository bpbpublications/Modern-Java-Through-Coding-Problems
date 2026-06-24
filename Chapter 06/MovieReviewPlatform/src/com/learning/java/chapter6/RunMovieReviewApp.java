/**
 * Chapter 6: Database connectivity with JDBC, NoSQL, ORM, Cloud - Movie Review Platform
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 */
package com.learning.java.chapter6;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


public class RunMovieReviewApp 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration().configure();
        try (SessionFactory sessionFactory = cfg.buildSessionFactory();
             Session session = sessionFactory.openSession()) 
        {
            session.beginTransaction();

            // Create users
            User user1 = new User("gaurav", "gaurav@example.com");
            User user2 = new User("pramod", "pramod@example.com");

            // Create movies
            Movie movie1 = new Movie("Interstellar", "Sci-Fi", 2014);
            Movie movie2 = new Movie("Parasite", "Thriller", 2019);

            // Persist
            session.persist(user1);
            session.persist(user2);
            session.persist(movie1);
            session.persist(movie2);

            session.getTransaction().commit();

            // Fetch back
            User fetchedUser = session.get(User.class, user1.getId());
            System.out.println("Fetched User: " + fetchedUser.getUsername());

            Movie fetchedMovie = session.get(Movie.class, movie2.getId());
            System.out.println("Fetched Movie: " + fetchedMovie.getTitle());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
