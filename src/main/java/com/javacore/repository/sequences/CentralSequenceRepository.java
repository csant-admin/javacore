package com.javacore.repository.sequences;

import com.javacore.model.sequences.CentralSequence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CentralSequenceRepository extends JpaRepository<CentralSequence, Integer> {
}


