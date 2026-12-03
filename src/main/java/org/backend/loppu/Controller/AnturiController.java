package org.backend.loppu.Controller;

import org.backend.loppu.Mapper.Mapper;
import org.backend.loppu.Model.DTO.AnturiWithTempDTO;
import org.backend.loppu.Model.DTO.AnturiWithTempListDTO;
import org.backend.loppu.Model.Entity.Anturi;
import org.backend.loppu.Model.DTO.AnturiDTO;
import org.backend.loppu.Service.AnturiService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/anturit")
public class AnturiController {


    private final AnturiService anturiService;
    private final Mapper mapper;

    public AnturiController(AnturiService anturiService, Mapper mapper) {
        this.anturiService = anturiService;
        this.mapper = mapper;
    }

    @GetMapping
    public List<AnturiDTO> GetAll() {
        return anturiService.findAll();
    }


    @GetMapping("/{status}")
    public List<Anturi> GetAllByStatus(@PathVariable Boolean status) {
        return anturiService.GetAllByStatus(status);
    }

    @PostMapping
    public AnturiDTO addNewAnturi(@RequestBody AnturiDTO anturiDTO) {
        Anturi anturi = mapper.DTOtoAnturi(anturiDTO);
        Anturi saved = anturiService.addNewAnturi(anturi);

        return mapper.anturiToDTO(saved);

    }

    @PostMapping({"/{id}/status"})
    public Anturi updateAnturiStatus(@PathVariable Long id) {
        return anturiService.updateAnturiStatus(id);
    }

    @GetMapping("/{id}/temp")
    public AnturiWithTempDTO getAnturiTemp(@PathVariable Long id) {
        return anturiService.getAnturiTemp(id);
    }

    @GetMapping("/{id}/temperatures")
    public AnturiWithTempListDTO getAnturiTempList(@PathVariable Long id) {
        return anturiService.getAnturiTemps(id);
    }



    @GetMapping("/{id}/range")
    public AnturiWithTempListDTO getTempsRange(@PathVariable Long id, @RequestParam LocalDateTime start, @RequestParam LocalDateTime end) {
        return anturiService.getAnturiTempsRange(id, start, end );
    }

}
