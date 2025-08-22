package org.race;

import  javax.persistence.*;
import java.util.List;
import  org.race.Team;

public class entity {
    public static void main(String[] args){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("race_persistence");
        EntityManager em = emf.createEntityManager();

        System.out.println("Start a hibernate test");

        //open a transaction
        em.getTransaction().begin();

        //create a new user team
        Team tm = new Team();
        tm.setTeam_name("Test Team");

        //making a new object persistence - save it to DB
        em.persist(tm);
        em.getTransaction().commit();

        System.out.println("New team ID is " + tm.getTeam_id());
    }
}