package org.backend.loppu.Mapper;

import org.backend.loppu.Model.Anturi;
import org.backend.loppu.Model.AnturiDTO;
import org.backend.loppu.Model.Block;
import org.backend.loppu.Model.BlockDTO;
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
                block.getAnturiList().stream().map(this::anturiToDTO).toList()
        );

    }

    public Block DTOtoBlock(BlockDTO blockDTO) {
        Block block = new Block();
        block.setName(blockDTO.getName());
        block.setAnturiList(blockDTO.getAnturiList().stream().map(this::DTOtoAnturi).toList());
        return block;
    }

}
