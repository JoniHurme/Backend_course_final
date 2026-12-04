package org.backend.loppu.Controller;

import org.apache.coyote.BadRequestException;
import org.backend.loppu.Mapper.Mapper;
import org.backend.loppu.Model.DTO.TemperatureDTO;
import org.backend.loppu.Model.Entity.Temperature;
import org.backend.loppu.Service.TemperatureService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/temp")
public class TemperatureController {

    private final TemperatureService temperatureService;
    private final Mapper mapper;

    public TemperatureController(TemperatureService temperatureService, Mapper mapper) {
        this.temperatureService = temperatureService;
        this.mapper = mapper;
    }

    @PostMapping
    public TemperatureDTO addTemp(@RequestBody TemperatureDTO temperatureDTO) throws BadRequestException {

        Temperature temperature = mapper.DTOtoTemp(temperatureDTO);
        Temperature saved = temperatureService.saveTemp(temperature, temperatureDTO.getAnturiID());
        return mapper.tempToDTO(saved);

    }

//    @GetMapping
//    public List<TemperatureDTO> getTemps() {
//
//        return temperatureService.getTemps().stream().map(mapper::tempToDTO).toList();
//    }

    @DeleteMapping("/{id}")
    public void deleteRecord(@PathVariable Long id) {
        temperatureService.deleteRecord(id);
    }

}
