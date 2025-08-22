package org.race;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name="race_db.tracks")
public class Track {
    private int track_id;
    private String track_place;
    private List<Racer> track_winners;

    @Id
    @Column(name="track_id")
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    public int getTrack_id(){
        return  this.track_id;
    }
    public void setTrack_id(int track_id) {
        this.track_id = track_id;
    }

    @Column(name="track_place")
    public String getTrack_place() {
        return this.track_place;
    }
    public void setTrack_place(String place) {
        this.track_place = place;
    }

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "race_db.track_racer", // Промежуточная таблица
            joinColumns = @JoinColumn(name = "track_id"), // Внешний ключ для Schedule
            inverseJoinColumns = @JoinColumn(name = "racer_id") // Внешний ключ для Team
    )
    @OrderColumn(name = "order_index")
    public List<Racer> getTrack_winners(){
        return this.track_winners;
    }
    public void setTrack_winners(List<Racer> trackWinners) {
        this.track_winners = trackWinners;
    }
}