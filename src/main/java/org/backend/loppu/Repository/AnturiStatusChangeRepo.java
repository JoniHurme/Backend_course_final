package org.backend.loppu.Repository;

import org.backend.loppu.Model.Entity.AnturiStatusChange;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnturiStatusChangeRepo extends JpaRepository<AnturiStatusChange, Long> {

    List<AnturiStatusChange> findAllByAnturi_Id(Long anturiId);


}
