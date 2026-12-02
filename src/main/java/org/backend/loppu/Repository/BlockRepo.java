package org.backend.loppu.Repository;

import org.backend.loppu.Model.Entity.Block;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BlockRepo extends JpaRepository<Block, Long> {

    Block findByAnturiList_id(Long anturi_id);

}
