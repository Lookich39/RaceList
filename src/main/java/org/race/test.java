package org.race;

import  javax.persistence.*;
import java.util.List;
import  org.race.Team;

public class test {
    public static void main(String[] args){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("race_persistence");
        EntityManager em = emf.createEntityManager();

        System.out.println("Start a hibernate test");

        //open a transaction
//        em.getTransaction().begin();

        //create a new user team
        Team tm = em.find(Team.class, 1);

        Track tk = em.find(Track.class, 1);
        /*
        for (Racer rc: listOfRacers) {
            System.out.println(rc.getRacer_name() + " " + rc.getRacer_last_name());

        }
         */
        System.out.println(tk.getTrack_place());

    }
}