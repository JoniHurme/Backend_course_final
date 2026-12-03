package org.backend.loppu.Mapper;

import org.backend.loppu.Model.DTO.*;
import org.backend.loppu.Model.Entity.Anturi;
import org.backend.loppu.Model.Entity.AnturiStatusChange;
import org.backend.loppu.Model.Entity.Block;
import org.backend.loppu.Model.Entity.Temperature;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class Mapper {


//    ANTURI STUFF
    public AnturiDTO anturiToDTO(Anturi anturi) {
        return new AnturiDTO(
                anturi.getName(),
                anturi.getStatus()
        );
    }

    public AnturiDTO anturiToDTO(Anturi anturi, Block block) {
        return new AnturiDTO(
                anturi.getName(),
                block.getName(),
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
                block.getAnturiList().stream().map(anturi -> anturiToDTO(anturi, block)).toList()
        );

    }

    public Block DTOtoBlock(BlockDTO blockDTO) {
        Block block = new Block();
        block.setName(blockDTO.getName());
        return block;
    }

//    Temperature stuff
    public Temperature DTOtoTemp(TemperatureDTO temperatureDTO) {
        Temperature temperature = new Temperature();
        temperature.setTemperature(temperatureDTO.getTemperature());
        temperature.setTimeStamp(temperatureDTO.getTimeStamp());
        return temperature;
    }

    public TemperatureDTO tempToDTO(Temperature temperature) {
        return new TemperatureDTO(
                temperature.getAnturi().getId(),
                temperature.getTemperature(),
                temperature.getTimeStamp(),
                temperature.getId()
        );
    }


    public AnturiWithTempDTO anturiWithTempDTO(Anturi anturi, Temperature temperature) {

        return new AnturiWithTempDTO(
                anturi.getName(),
                anturi.getStatus(),
                temperature.getTemperature(),
                temperature.getTimeStamp()
        );
    }

//    Another constructor with 0 for temperature and null for timestamp.
    public AnturiWithTempDTO anturiWithTempDTO(Anturi anturi) {
        return new AnturiWithTempDTO(
                anturi.getName(),
                anturi.getStatus(),
                0,
                null
        );
    }


    public AnturiWithTempListDTO anturiWithTempListDTO(Anturi anturi, Block block, List<Temperature> temperature) {
        return new AnturiWithTempListDTO(
                anturi.getName(),
                block.getName(),
                anturi.getStatus(),
                temperature.stream().map(this::tempToDTO).toList()
        );
    }

    public StatusChangeDTO statusChangeDTO(AnturiStatusChange anturiStatusChange) {
        return new StatusChangeDTO(
                anturiStatusChange.getAnturi().getName(),
                anturiStatusChange.isStatusChange(),
                anturiStatusChange.getTimeStamp()
        );
    }




}
