package org.backend.loppu.Repository;

import org.backend.loppu.Model.Entity.Temperature;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TemperatureRepo extends JpaRepository<Temperature, Long> {
    List<Temperature> findByAnturi_IdOrderByTimeStampAsc(Long anturiId);

    List<Temperature> findByAnturi_IdOrderByTimeStampDesc(Long anturiId);

    List<Temperature> findAllByAnturi_IdAndTimeStampBetween(Long anturiId, LocalDateTime timeStampAfter, LocalDateTime timeStampBefore);
}
