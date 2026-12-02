package org.backend.loppu.Model.DTO;

import java.time.LocalDateTime;

public class AnturiWithTempDTO {

    private String name;
    private Boolean status;
    private int temperature;
    private LocalDateTime timeStamp;


    public AnturiWithTempDTO(String name, Boolean status, int temperature, LocalDateTime timeStamp) {
        this.name = name;
        this.status = status;
        this.temperature = temperature;
        this.timeStamp = timeStamp;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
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
        this.timeStamp = timeStamp;
    }
}
