package org.backend.loppu.Model.DTO;

import java.util.List;

public class AnturiWithTempListDTO {

    private String name;
    private String block;
    private boolean status;
    private List<TemperatureDTO> temperatureList;

    public AnturiWithTempListDTO(String name, String blockname, boolean status, List<TemperatureDTO> temperatureList) {
        this.name = name;
        this.block = blockname;
        this.status = status;
        this.temperatureList = temperatureList;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public List<TemperatureDTO> getTemperatureList() {
        return temperatureList;
    }

    public void setTemperatureList(List<TemperatureDTO> temperatureList) {
        this.temperatureList = temperatureList;
    }

    public String getBlock() {
        return block;
    }

    public void setBlock(String block) {
        this.block = block;
    }
}
