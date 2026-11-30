package org.backend.loppu.Service;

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

    public List<Anturi> getBlockAnturi(Long id) {

        Block block = getBlockById(id);
        List<Anturi> list = block.getAnturiList();

        return list;
    }
}
