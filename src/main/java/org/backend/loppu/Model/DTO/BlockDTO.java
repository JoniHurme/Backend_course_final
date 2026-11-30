package org.backend.loppu.Model.DTO;

import java.util.List;

public class BlockDTO {
    private String name;
    private List<AnturiDTO> anturiList;
    private Long id;


    public BlockDTO(String name, Long id, List<AnturiDTO> anturiList ) {
        this.name = name;
        this.id = id;
        this.anturiList = anturiList;
    }


    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public List<AnturiDTO> getAnturiList() {
        return anturiList;
    }
    public Long getId() {
        return id;
    }
}

