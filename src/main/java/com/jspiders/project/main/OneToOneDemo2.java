package com.jspiders.project.main;

import com.jspiders.project.bms.Movie;
import com.jspiders.project.bms.MovieMetadata;
import com.jspiders.project.bms.MovieStatus;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;

public class OneToOneDemo2 {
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

    public static void saveMovie(){
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        Movie movie = new Movie();
        movie.setTitle("K.G.F - 2");
        movie.setStatus(MovieStatus.AVAILABLE);
        movie.setDuration(135);
        movie.setCertification("U/A");
        movie.setLanguage("KANNADA");
        movie.setCreatedBy(123l);
        movie.setCreatedAt(LocalDate.now());

        MovieMetadata metaData = new MovieMetadata();
        metaData.setFormat("3D");
        metaData.setGenere("ACTION");
        metaData.setRating(4.5);
        metaData.setRealease_date(LocalDate.now());

        movie.setMetadata(metaData);

        session.persist(movie);
        System.out.println("Movie and its meta data added");
        transaction.commit();

        session.close();
        sessionFactory.close();
    }

    public static void deleteMovie(Long id){
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        Movie movie = session.find(Movie.class,id);
        session.remove(movie);

        System.out.println("Movie and Meta data of Movie deleted");
        transaction.commit();

        session.close();
        sessionFactory.close();
    }

    public static void getMovie(long id) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        Movie movie = session.find(Movie.class,id);
        System.out.println(movie);

        System.out.println("Movie and Meta data fetched");
        transaction.commit();

        session.close();
        sessionFactory.close();
    }

    public static void main(String[] args) {
        System.out.println("program starts...");

        System.out.println("3.open the session");
        Session session = sessionFactory.openSession();

//          saveMovie();
//        deleteMovie(1l);
        getMovie(1l);


        System.out.println("4.close the session");
        session.close();

        System.out.println("5.close the SessionFactory");
        sessionFactory.close();

        System.out.println("program ends...");
    }
}