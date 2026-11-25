package org.backend.loppu.Model;

import java.util.List;

public class BlockDTO {
    private String name;
    private List<Anturi> anturiList;


    public BlockDTO(
            String name, List<Anturi> anturiList) {
        this.name = name;
        this.anturiList = anturiList;
    }


    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public List<Anturi> getAnturiList() {
        return anturiList;
    }
    public void setAnturiList(List<Anturi> anturiList) {
        this.anturiList = anturiList;
    }
}

