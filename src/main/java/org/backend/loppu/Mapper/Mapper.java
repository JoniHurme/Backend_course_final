package org.backend.loppu.Mapper;

import org.backend.loppu.Model.Entity.Anturi;
import org.backend.loppu.Model.DTO.AnturiDTO;
import org.backend.loppu.Model.Entity.Block;
import org.backend.loppu.Model.DTO.BlockDTO;
import org.springframework.stereotype.Component;

@Component
public class Mapper {


//    ANTURI STUFF
    public AnturiDTO anturiToDTO(Anturi anturi) {
        return new AnturiDTO(
                anturi.getName(),
                anturi.getStatus()
        );
    }

    public Anturi DTOtoAnturi(AnturiDTO anturiDTO) {
        Anturi anturi = new Anturi();
        anturi.setName(anturiDTO.getName());
        anturi.setStatus(anturiDTO.getStatus());
        return anturi;
    }

//    BLOCK STUFF
    public BlockDTO blockToDTO(Block block) {
        return new BlockDTO(
                block.getName(),
                block.getId(),
                block.getAnturiList().stream().map(this::anturiToDTO).toList()
        );

    }

    public Block DTOtoBlock(BlockDTO blockDTO) {
        Block block = new Block();
        block.setName(blockDTO.getName());
        return block;
    }

}
