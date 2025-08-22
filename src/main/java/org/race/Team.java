package org.race;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name="race_db.teams")
public class Team {
    private int team_id;
    private String team_name;
    private List<Racer> team_racers;
    private List<Schedule> schedules;

    @Id
    @Column(name="team_id")
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    public int getTeam_id(){
        return  this.team_id;
    }
    public void setTeam_id(int team_id) {
        this.team_id = team_id;
    }

    @Column(name="team_name")
    public String getTeam_name(){
        return  this.team_name;
    }
    public void setTeam_name(String team_name) {
        this.team_name = team_name;
    }

    @OneToMany(mappedBy = "racer_team", orphanRemoval = true)
    public List<Racer> getTeam_racers(){
        return  this.team_racers;
    }
    public void setTeam_racers(List<Racer> team_racers) {
        this.team_racers = team_racers;
    }

    @ManyToMany
    @JoinTable(
            name = "team_schedule",
            joinColumns = @JoinColumn(name = "team_id"),
            inverseJoinColumns = @JoinColumn(name = "schedule_id")
    )

    public List<Schedule> getSchedules() {
        return schedules;
    }

    public void setSchedules(List<Schedule> schedules) {
        this.schedules = schedules;
    }
}
