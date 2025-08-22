package org.race;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "race_db.racers")
public class Racer {
    @Id
    @Column(name = "racer_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int racer_id;

    @Column(name = "racer_name")
    private String racer_name;

    @Column(name = "racer_last_name")
    private String racer_last_name;

    @Column(name = "racer_point")
    private int racer_point;

    @ManyToOne
    @JoinColumn(name = "racer_team")
    private Team racer_team;

    @ManyToMany(mappedBy = "track_winners", cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.LAZY)
    private List<Track> racer_tracks;

    // Getters and setters
    public int getRacer_id() {
        return this.racer_id;
    }

    public void setRacer_id(int racer_id) {
        this.racer_id = racer_id;
    }

    public String getRacer_name() {
        return this.racer_name;
    }

    public void setRacer_name(String racer_name) {
        this.racer_name = racer_name;
    }

    public String getRacer_last_name() {
        return this.racer_last_name;
    }

    public void setRacer_last_name(String racer_last_name) {
        this.racer_last_name = racer_last_name;
    }

    public int getRacer_point() {
        return this.racer_point;
    }

    public void setRacer_point(int racer_point) {
        this.racer_point = racer_point;
    }

    public Team getRacer_team() {
        return this.racer_team;
    }

    public void setRacer_team(Team racer_team) {
        this.racer_team = racer_team;
    }

    @ManyToMany
    @JoinTable(
            name = "track_racer",
            joinColumns = @JoinColumn(name = "racer_id"),
            inverseJoinColumns = @JoinColumn(name = "track_id")
    )

    public List<Track> getRacer_tracks() {
        return this.racer_tracks;
    }

    public void setRacer_tracks(List<Track> racer_tracks) {
        this.racer_tracks = racer_tracks;
    }
}
