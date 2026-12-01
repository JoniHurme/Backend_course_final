package org.backend.loppu.Service;

import org.backend.loppu.Model.Entity.Temperature;
import org.backend.loppu.Repository.TemperatureRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TemperatureService {

    private final TemperatureRepo temperatureRepo;
    private final AnturiService anturiService;

    public TemperatureService(TemperatureRepo temperatureRepo, AnturiService anturiService) {
        this.temperatureRepo = temperatureRepo;
        this.anturiService = anturiService;
    }

    public List<Temperature> getTemps() {

        return temperatureRepo.findAll();
    }

    public Temperature saveTemp(Temperature temperature, Long anturiID) {

        temperature.setAnturi(anturiService.getAnturiById(anturiID));

        return temperatureRepo.save(temperature);
    }

    public void deleteRecord(Long id) {
        temperatureRepo.deleteById(id);
    }
}
