package org.backend.loppu.Model.DTO;


import java.time.LocalDateTime;

public class TemperatureDTO {
    private Long id;
    private Long anturiID;
    private float temperature;
    private LocalDateTime timeStamp;

    public TemperatureDTO(Long anturiID, float temperature, LocalDateTime timeStamp, Long id) {
        this.id = id;
        this.anturiID = anturiID;
        this.temperature = temperature;
        this.timeStamp = timeStamp;
    }

    public Long getId() {
        return id;
    }

    public Long getAnturiID() {
        return anturiID;
    }

    public void setAnturiID(Long anturiID) {
        this.anturiID = anturiID;
    }

    public float getTemperature() {
        return temperature;
    }

    public void setTemperature(float temperature) {
        this.temperature = temperature;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

}
