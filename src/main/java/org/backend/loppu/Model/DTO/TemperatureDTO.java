package org.backend.loppu.Model.DTO;


import java.time.LocalDateTime;

public class TemperatureDTO {
    private Long anturiID;
    private int temperature;
    private LocalDateTime timeStamp;

    public TemperatureDTO(
            Long anturiID,
            int temperature, LocalDateTime timeStamp) {
        this.anturiID = anturiID;
        this.temperature = temperature;
        this.timeStamp = timeStamp;
    }

    public Long getAnturiID() {
        return anturiID;
    }

    public void setAnturiID(Long anturiID) {
        this.anturiID = anturiID;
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

}
