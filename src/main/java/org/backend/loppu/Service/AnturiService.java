package org.backend.loppu.Service;

import org.backend.loppu.Mapper.Mapper;
import org.backend.loppu.Model.DTO.AnturiDTO;
import org.backend.loppu.Model.DTO.AnturiWithTempDTO;
import org.backend.loppu.Model.DTO.AnturiWithTempListDTO;
import org.backend.loppu.Model.Entity.Anturi;
import org.backend.loppu.Model.Entity.Block;
import org.backend.loppu.Model.Entity.Temperature;
import org.backend.loppu.Repository.AnturiRepo;
import org.backend.loppu.Repository.BlockRepo;
import org.backend.loppu.Repository.TemperatureRepo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class AnturiService {

    private final AnturiRepo anturiRepo;
    private final TemperatureRepo temperatureRepo;
    private final BlockRepo blockRepo;
    private final Mapper mapper;

    private final AnturiStatusChangeService anturiStatusChangeService;

    public AnturiService(AnturiRepo anturiRepo, TemperatureRepo temperatureRepo, BlockRepo blockRepo, Mapper mapper, AnturiStatusChangeService anturiStatusChangeService) {
        this.anturiRepo = anturiRepo;
        this.temperatureRepo = temperatureRepo;
        this.blockRepo = blockRepo;
        this.mapper = mapper;
        this.anturiStatusChangeService = anturiStatusChangeService;
    }

    public Block getBlockName(Long id) {
        return blockRepo.findByAnturiList_id(id);
    }


    public Anturi getAnturiById(Long id) {
        return anturiRepo.findById(id).orElseThrow(() -> new IllegalArgumentException("Anturia ei ole" + id));
    }


//    GET
    public List<AnturiDTO> findAll() {

        List<Anturi> anturiList = anturiRepo.findAll();
        List<AnturiDTO> anturiDTOList = new ArrayList<>();

        for (Anturi anturi : anturiList) {

            Block block = getBlockName(anturi.getId());
            anturiDTOList.add(mapper.anturiToDTO(anturi, block));
        }

        return anturiDTOList;
    }


    public List<AnturiDTO> getAllByStatus(Boolean status) {

        List<Anturi> anturiList = anturiRepo.findAllByStatus(status);
        List<AnturiDTO> anturiDTOList = new ArrayList<>();

        for (Anturi anturi : anturiList) {
            Block block = getBlockName(anturi.getId());
            anturiDTOList.add(mapper.anturiToDTO(anturi, block));
        }

        return anturiDTOList;
    }

//    POST
    public Anturi addNewAnturi(Anturi anturi) {
        return anturiRepo.save(anturi);
    }

    public Anturi updateAnturiStatus(Long id) {
//        Get the wanted anturi to be manipulated.
        Anturi anturi = getAnturiById(id);

//        IDE suggested simplified if else statement. Looks quite funky.
        anturi.setStatus(!anturi.getStatus());

        anturiStatusChangeService.logStatusChange(anturi);

        anturiRepo.save(anturi);
        return anturi;
    }


//    A function to get the specific anturi and the temperature readings from the same anturi. Then smashing them together in one DTO.
    public AnturiWithTempDTO getAnturiTemp(Long id) {

        Anturi anturi = getAnturiById(id);
        List<Temperature> temperatureList = temperatureRepo.findByAnturi_IdOrderByTimeStampAsc(id);

//        Check if the temperatureList is empty and return the wanted DTO but with 0 as the temperature reading and null timestamp.
        if (temperatureList.isEmpty()) {
            return mapper.anturiWithTempDTO(anturi);
        }

//        Take the list and stream through it keeping only the latest result.
        Temperature temperature = temperatureList.stream().reduce((first, last) -> last).get();


        return mapper.anturiWithTempDTO(anturi, temperature);
    }

    public AnturiWithTempListDTO getAnturiTemps(Long id) {

        Anturi anturi = getAnturiById(id);

//        Get the block name from the block repo.
        Block block = blockRepo.findByAnturiList_id(anturi.getId());
        List<Temperature> temperatureList = temperatureRepo.findByAnturi_IdOrderByTimeStampDesc(anturi.getId());

        return mapper.anturiWithTempListDTO(anturi, block, temperatureList.stream().limit(10).toList());
    }

    public AnturiWithTempListDTO getAnturiTempsRange(Long id, LocalDateTime start, LocalDateTime end) {

        Anturi anturi = getAnturiById(id);
        Block block = blockRepo.findByAnturiList_id(anturi.getId());
        List<Temperature> temperatureList = temperatureRepo.findAllByAnturi_IdAndTimeStampBetween(id, start, end);

        return mapper.anturiWithTempListDTO(anturi, block, temperatureList.stream().toList());
    }

}
