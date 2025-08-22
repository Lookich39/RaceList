package org.race;

import javax.persistence.*;

@Entity
@Table(name="race_db.competitions")
public class Competition {
    private int competition_id;
    private String competition_name;

    @Id
    @Column(name="competition_id")
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    public int getCompetition_id(){
        return  this.competition_id;
    }
    public void setCompetition_id(int competition_id) {
        this.competition_id = competition_id;
    }

    @Column(name="competition_name")
    public String getCompetition_name() {
        return this.competition_name;
    }
    public void setCompetition_name(String competition_name) {
        this.competition_name = competition_name;
    }
}
