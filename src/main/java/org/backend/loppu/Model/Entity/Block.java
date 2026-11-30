package org.backend.loppu.Model.Entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "block")
public class Block {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

//    OneToMany relation with the anturi. Many anturi can be in one block but one anturi can only be in one block.
    @OneToMany
    @JoinColumn(name = "block_id")
    private List<Anturi> anturiList = new ArrayList<>();
    public List<Anturi> getAnturiList() {
        return anturiList;
    }
    public void setAnturiList(List<Anturi> anturiList) {
        this.anturiList = anturiList;
    }

    public void setId(Long id) {
        this.id = id;
    }
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

}
