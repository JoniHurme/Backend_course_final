package org.backend.loppu.Model.DTO;

import java.time.LocalDateTime;

public class StatusChangeDTO {


    private String anturiName;
    private boolean changedStatus;
    private LocalDateTime timeStamp;

    public StatusChangeDTO(String anturiName, boolean changedStatus, LocalDateTime timeStamp) {
        this.anturiName = anturiName;
        this.changedStatus = changedStatus;
        this.timeStamp = timeStamp;
    }

    public boolean isChangedStatus() {
        return changedStatus;
    }

    public void setChangedStatus(boolean changedStatus) {
        this.changedStatus = changedStatus;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }

    public String getAnturiName() {
        return anturiName;
    }

    public void setAnturiName(String anturiName) {
        this.anturiName = anturiName;
    }
}
