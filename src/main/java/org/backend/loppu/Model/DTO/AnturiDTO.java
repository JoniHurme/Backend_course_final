package org.backend.loppu.Model.DTO;

public class AnturiDTO {
    private String name;
    private boolean status;


    public AnturiDTO(String name, boolean status) {
        this.name = name;
        this.status = status;
    }


    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public boolean getStatus() {
        return status;
    }
    public void setStatus() {
        this.status = status;
    }

}
