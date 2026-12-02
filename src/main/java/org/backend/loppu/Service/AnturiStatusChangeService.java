package org.backend.loppu.Service;

import org.backend.loppu.Mapper.Mapper;
import org.backend.loppu.Model.DTO.StatusChangeDTO;
import org.backend.loppu.Model.Entity.Anturi;
import org.backend.loppu.Model.Entity.AnturiStatusChange;
import org.backend.loppu.Repository.AnturiStatusChangeRepo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AnturiStatusChangeService {

    private final AnturiStatusChangeRepo anturiStatusChangeRepo;
    private final Mapper mapper;

    public AnturiStatusChangeService(AnturiStatusChangeRepo anturiStatusChangeRepo, Mapper mapper) {
        this.anturiStatusChangeRepo = anturiStatusChangeRepo;
        this.mapper = mapper;
    }

    public List<StatusChangeDTO> getStatusChanges() {
        return anturiStatusChangeRepo.findAll().stream().map(mapper::statusChangeDTO).toList();
    }

    public AnturiStatusChange logStatusChange(Anturi anturi) {

        AnturiStatusChange anturiStatusChange = new AnturiStatusChange();

        anturiStatusChange.setAnturi(anturi);
        anturiStatusChange.setStatusChange(anturi.getStatus());
        anturiStatusChange.setTimeStamp(anturiStatusChange.getTimeStamp());

        return anturiStatusChangeRepo.save(anturiStatusChange);
    }
}
