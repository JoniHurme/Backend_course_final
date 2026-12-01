package org.backend.loppu.Repository;

import org.backend.loppu.Model.Entity.Temperature;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TemperatureRepo extends JpaRepository<Temperature, Long> {
}
