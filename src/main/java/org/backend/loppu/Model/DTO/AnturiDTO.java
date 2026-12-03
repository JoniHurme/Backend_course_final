package org.backend.loppu.Model.DTO;

public class AnturiDTO {
    private String name;
    private String block;
    private boolean status;

    public AnturiDTO() {

    }

    public AnturiDTO(String name, boolean status) {
        this.name = name;
        this.status = status;
    }

    public AnturiDTO(String name, String block, boolean status) {
        this.name = name;
        this.block = block;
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

    public String getBlock() {
        return block;
    }

    public void setBlock(String block) {
        this.block = block;
    }
}
