package org.backend.loppu.Mapper;

import org.backend.loppu.Model.DTO.AnturiWithTempDTO;
import org.backend.loppu.Model.DTO.TemperatureDTO;
import org.backend.loppu.Model.Entity.Anturi;
import org.backend.loppu.Model.DTO.AnturiDTO;
import org.backend.loppu.Model.Entity.Block;
import org.backend.loppu.Model.DTO.BlockDTO;
import org.backend.loppu.Model.Entity.Temperature;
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



}
