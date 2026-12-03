package org.backend.loppu.Service;

import org.apache.coyote.BadRequestException;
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

    public Temperature saveTemp(Temperature temperature, Long anturiID) throws BadRequestException {

        temperature.setAnturi(anturiService.getAnturiById(anturiID));

//        Check if the anturi status is false. If it is it returns with status 400 which stands for Bad Request.
//        This means that when the anturi is in false status (error status) it can not post new temperature data.
//        Technically what the spec wants.
        if (!temperature.getAnturi().getStatus()) {

            throw new BadRequestException("Anturi on virhe tilassa.");
        }

        return temperatureRepo.save(temperature);
    }

    public void deleteRecord(Long id) {
        temperatureRepo.deleteById(id);
    }
}
