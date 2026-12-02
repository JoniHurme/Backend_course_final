package org.backend.loppu.Service;

import org.backend.loppu.Model.DTO.AnturiWithTempDTO;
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

    public Block createBlock(Block block) {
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
        List<AnturiWithTempDTO> resultList = anturiList.stream().
                map(anturi -> anturiService.getAnturiTemp(anturi.getId())).toList();

        return resultList;
    }
}
