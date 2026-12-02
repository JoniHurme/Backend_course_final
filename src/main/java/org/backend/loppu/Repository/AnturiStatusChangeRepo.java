package org.backend.loppu.Repository;

import org.backend.loppu.Model.Entity.AnturiStatusChange;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnturiStatusChangeRepo extends JpaRepository<AnturiStatusChange, Long> {
}
