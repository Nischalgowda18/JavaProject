package com.jspiders;

import com.jspiders.project.bms.Movie;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Scanner;

public class MovieHQLbyParameter {
    public static void main(String[] args) {

        final Scanner sc = new Scanner(System.in);
        System.out.println("Program starts");
        //load configuration
        Configuration config = new Configuration();
        config.configure("hibernate.cfg.xml");

        //build session factory
        SessionFactory sessionFactory = config.buildSessionFactory();
        System.out.println("sessionFactory created..");

        //get session from session factory
        Session session = sessionFactory.openSession();//connect to db
        System.out.println("session created..");

        //logics FROM Entity ref WHERE ref.dataMember = value;
        String selectUsersByName_HQL = "FROM Movie m WHERE m.status = :status";

        String status = sc.next();
        Query<Movie> query2 = session.createQuery(selectUsersByName_HQL, Movie.class);
        List<Movie> resultlist = query2.getResultList();
        for (Movie movie : resultlist) {
            System.out.println(movie);
        }
        //close session
        session.close();
        System.out.println("session closed..");
        //close session factory
        sessionFactory.close();
        System.out.println("sessionFactory closed..");

        System.out.println("Program ends...");
    }
}