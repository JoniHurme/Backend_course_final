package org.backend.loppu.Service;

import jakarta.transaction.Transactional;
import org.backend.loppu.Model.DTO.AnturiDTO;
import org.backend.loppu.Model.DTO.AnturiWithTempDTO;
import org.backend.loppu.Model.DTO.BlockDTO;
import org.backend.loppu.Model.Entity.Anturi;
import org.backend.loppu.Model.Entity.Block;
import org.backend.loppu.Repository.BlockRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BlockService {

    private final BlockRepo blockRepo;
    private final AnturiService anturiService;

    public BlockService(BlockRepo blockRepo, AnturiService anturiService) {
        this.blockRepo = blockRepo;
        this.anturiService = anturiService;
    }


    public List<Block> getAllBlocks() {
        return new ArrayList<>(blockRepo.findAll());
    }

    public Block getBlockById(Long id) {
        return blockRepo.findById(id).orElseThrow(() -> new IllegalArgumentException("Lohkoa ei ole " + id));
    }

    @Transactional
    public Block createBlock(Block block) {
        blockRepo.save(block);

        Anturi anturi = new Anturi();
        anturi.setName("anturi");

        block.getAnturiList().add(anturiService.addNewAnturi(anturi));

        return blockRepo.save(block);
    }

    public Block addToBlock(Long id, Long anturi_id) {

        Block block = getBlockById(id);
        Anturi anturi = anturiService.getAnturiById(anturi_id);

        List<Anturi> list = block.getAnturiList();
        list.add(anturi);

        blockRepo.save(block);

        return block;
    }

    public List<AnturiWithTempDTO> getBlockAnturit(Long id) {

//        Same as before
        Block block = getBlockById(id);
        List<Anturi> anturiList = block.getAnturiList();

//        Stream the list into a new list mapping the anturi and the temperatures into the dto in the list.

        return anturiList.stream().map(anturi -> anturiService.getAnturiTemp(anturi.getId())).toList();
    }

//    Create new anturi and attach it to a block right away.
    @Transactional
    public Block createAnturi(Long id, Anturi anturi) {

        Block block = getBlockById(id);

        List<Anturi> anturiList = block.getAnturiList();
        anturiList.add(anturiService.addNewAnturi(anturi));

        blockRepo.save(block);

        return block;
    }
}
