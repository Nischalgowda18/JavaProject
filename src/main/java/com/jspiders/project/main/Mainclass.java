package com.jspiders.project.main;

import com.jspiders.project.bms.Movie;
import com.jspiders.project.bms.MovieStatus;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;

public class Mainclass {
    private static SessionFactory sessionFactory = null;

    static
    {
        //load configuration
        System.out.println("1.Load Configuration");
        Configuration config = new Configuration();
        config.configure("hibernate.bms.cfg.xml");

        //create sessionfactory
        System.out.println("2.Create SessionFactory");
        sessionFactory = config.buildSessionFactory();
    }


    public static void addMovie()
    { //create session
        System.out.println("3.Create Session");
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        //logics
        Movie movie1 = new Movie();
        movie1.setTitle("Kantara");
        movie1.setLanguage("KAN");
        movie1.setCertification("U/A");
        movie1.setDuration(180);
        movie1.setStatus(MovieStatus.AVAILABLE);
        movie1.setCreatedAt(LocalDate.now());
        movie1.setCreatedBy(123l);

        try {
            System.out.println("4.Save Entity to DB");
            session.persist(movie1);//persist-->save
            transaction.commit();
            System.out.println("Save Entity to DB SUCCESS");
        }
        catch (Exception ex) {
            ex.printStackTrace();
            transaction.rollback();
        }
        System.out.println("5.Close Session");
        session.close();
    }

    public static void updateMovie()
    {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        System.out.println("Find the movie by id");
        Movie movie = session.find(Movie.class,1);//select * from movie where id =1;

        System.out.println("Update the movie data");
        movie.setDuration(150);
        movie.setStatus(MovieStatus.AVAILABLE);
        movie.setUpdatedAt(LocalDate.now());
        movie.setUpdatedBy(123l);

        session.merge(movie);//update db
        transaction.commit();

        System.out.println("UPDATE SUCCESS");
        System.out.println("5.Close Session");
        session.close();
    }

    public static void getMovie(Long id){
        Session session =sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        Movie movie = session.find(Movie.class,id);
        System.out.println("Movie Found");
        System.out.println(movie);
        session.close();
    }
    public static void deleteMovie(Long id){
        Session session =sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        Movie movie = session.find(Movie.class,id);
        session.remove(movie);
        transaction.commit();
        System.out.println("Movie Details deleted");
        session.close();
    }


    public static void main(String[] args) {
        System.out.println("Program starts...");

        //addMovie();
        //updateMovie();
        //getMovie(1);
        deleteMovie(2l);

        System.out.println("6.Close Session Factory");
        sessionFactory.close();

        System.out.println("Program ends...");
    }
}