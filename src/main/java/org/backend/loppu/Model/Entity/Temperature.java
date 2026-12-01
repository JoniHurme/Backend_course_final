package org.backend.loppu.Model.Entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "temperature")
public class Temperature {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//    ManyToOne relation with anturi.
    @ManyToOne
    @JoinColumn(name = "anturi_id")

    private Anturi anturi;

    private int temperature;
    private LocalDateTime timeStamp;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getTemperature() {
        return temperature;
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = LocalDateTime.now();
    }

    public Anturi getAnturi() {
        return anturi;
    }

    public void setAnturi(Anturi anturi) {
        this.anturi = anturi;
    }
}
