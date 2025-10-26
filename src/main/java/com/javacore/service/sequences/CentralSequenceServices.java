package com.javacore.service.sequences;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.javacore.model.sequences.CentralSequence;
import com.javacore.repository.sequences.CentralSequenceRepository;
import org.slf4j.Logger;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CentralSequenceServices {
    private static final Logger logger = LoggerFactory.getLogger(CentralSequenceServices.class);

    @Autowired
    private CentralSequenceRepository repository;

    /**
     * Safely increments the userId sequence and returns the newly formatted value (e.g. USR00007)
     */
    @Transactional
    public String generateNextUserId() {
        try {
            // Fetch current sequence record (assuming id=1)
            CentralSequence sequence = repository.findById(1)
                    .orElseThrow(() -> new IllegalStateException("Central sequence record not found."));

            int currentValue;
            try {
                currentValue = Integer.parseInt(sequence.getUserId());
            } catch (NumberFormatException ex) {
                logger.error("Invalid numeric format for userId in central_sequence: {}", sequence.getUserId());
                throw new IllegalStateException("Invalid sequence format. Expected numeric value.", ex);
            }

            int nextValue = currentValue + 1;
            sequence.setUserId(String.valueOf(nextValue));
            repository.save(sequence);

            String formatted = String.format("USR%05d", nextValue);
            logger.info("Generated new user ID sequence: {}", formatted);

            return formatted;

        } catch (IllegalStateException ex) {
            logger.warn("Failed to generate new user ID: {}", ex.getMessage());
            throw ex; // rethrow so upper layers can handle
        } catch (Exception ex) {
            logger.error("Unexpected error generating user ID: {}", ex.getMessage(), ex);
            throw new RuntimeException("Unexpected error generating new user ID.", ex);
        }
    }
}

