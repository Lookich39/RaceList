package org.race;


import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name="race_db.schedules")
public class Schedule {
    private int schedule_id;
    private Competition competition;
    private LocalDate date;
    private Track track_of_schedule;
    private List<Team> teams_of_schedule;

    @Id
    @Column(name="schedule_id")
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    public int getSchedule_id(){
        return  this.schedule_id;
    }
    public void setSchedule_id(int schedule_id) {
        this.schedule_id = schedule_id;
    }

    @ManyToOne
    @JoinColumn(name="competition")
    public Competition getCompetition(){
        return this.competition;
    }
    public void setCompetition(Competition competition) {
        this.competition = competition;
    }

    @Column(name="date")
    public LocalDate getDate(){
        return this.date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }

    @ManyToOne
    @JoinColumn(name="track_of_schedule")
    public Track getTrack_of_schedule(){
        return this.track_of_schedule;
    }
    public void setTrack_of_schedule(Track trackOfSchedule) {
        this.track_of_schedule = trackOfSchedule;
    }

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "race_db.team_schedule", // Промежуточная таблица
            joinColumns = @JoinColumn(name = "schedule_id"), // Внешний ключ для Schedule
            inverseJoinColumns = @JoinColumn(name = "team_id") // Внешний ключ для Team
    )

    public List<Team> getTeams_of_schedule(){
        return this.teams_of_schedule;
    }
    public void setTeams_of_schedule(List<Team> teamsOfSchedule) {
        this.teams_of_schedule = teamsOfSchedule;
    }
}
