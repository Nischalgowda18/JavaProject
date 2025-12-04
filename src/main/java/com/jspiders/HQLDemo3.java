package com.jspiders;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Scanner;

public class HQLDemo3 {
    public static void login(){
        Scanner sc = new Scanner(System.in);
        //load configuration
        Configuration config = new Configuration();
        config.configure("hibernate.cfg.xml");

        //build session factory
        SessionFactory sessionFactory = config.buildSessionFactory();
        System.out.println("sessionFactory created..");

        //get session from session factory
        Session session = sessionFactory.openSession();//connect to db
        System.out.println("session created..");
        System.out.println("Enter Mobile no");
        String mobile = sc.nextLine();
        System.out.println("Enter Password");
        String password = sc.nextLine();

        //logics FROM Entity ref WHERE ref.dataMember = value;
        String selectUsersByName_HQL = "FROM Users usr WHERE usr.mobile = :mobile and usr.password= :password";
        Query<Users> query = session.createQuery(selectUsersByName_HQL, Users.class);

        query.setParameter("mobile",mobile);
        query.setParameter("password",password);
        Users users = query.uniqueResult();
        System.out.println(users);

        if(users!=null){
            System.out.println("Login Successful!!");
        }
        else{
            System.out.println("Login failed!!");
        }
        //close session
        session.close();
        System.out.println("session closed..");

        sessionFactory.close();
        System.out.println("sessionFactory closed");

    }

    public static void main(String[] args) {
        login();

    }
}
