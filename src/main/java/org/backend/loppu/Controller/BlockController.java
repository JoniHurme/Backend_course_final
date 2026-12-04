package org.backend.loppu.Controller;

import org.backend.loppu.Mapper.Mapper;
import org.backend.loppu.Model.DTO.AnturiDTO;
import org.backend.loppu.Model.DTO.AnturiWithTempDTO;
import org.backend.loppu.Model.Entity.Block;
import org.backend.loppu.Model.DTO.BlockDTO;
import org.backend.loppu.Service.BlockService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/blocks")
public class BlockController {

    private final BlockService blockService;
    private final Mapper mapper;

    public BlockController(BlockService blockService, Mapper mapper) {
        this.blockService = blockService;
        this.mapper = mapper;
    }

//    @GetMapping
//    public List<BlockDTO> getAllBlocks() {
//
//        return blockService.getAllBlocks().stream().map(mapper::blockToDTO).toList();
//    }

    @PostMapping
    public BlockDTO createBlock(@RequestBody BlockDTO blockDTO) {

//        Convert blockDTO to block before sending it to the service layer.
        Block block = mapper.DTOtoBlock(blockDTO);
//        Converting the response from the service layer into a DTO.
        Block saved = blockService.createBlock(block);

        return mapper.blockToDTO(saved);
    }

    @PostMapping("/{id}/create/anturi")
    public BlockDTO createAnturi(@PathVariable Long id, @RequestBody AnturiDTO anturiDTO) {

        return mapper.blockToDTO(blockService.createAnturi(id, mapper.DTOtoAnturi(anturiDTO)));
    }

    @PostMapping("/{id}/add/anturi")
    public BlockDTO addAnturi(@PathVariable Long id, @RequestBody Long anturi_id) {

        Block response = blockService.addToBlock(id, anturi_id);

        return mapper.blockToDTO(response);
    }


    @GetMapping("/{id}/anturit")
    public List<AnturiWithTempDTO> listAnturit(@PathVariable Long id) {
        return blockService.getBlockAnturit(id);
    }



}
