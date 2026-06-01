package org.example.service;

import org.example.dao.TrainerDao;
import org.example.model.Trainer;
import org.example.util.UserCredentialsUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class TrainerService {

    private static final Logger LOGGER = LoggerFactory.getLogger(TrainerService.class);

    private TrainerDao trainerDao;
    private long idCounter = 1;

    @Autowired
    public void setTrainerDao(TrainerDao trainerDao) {
        this.trainerDao = trainerDao;
    }

    public Trainer createProfile(Trainer trainer) {
        trainer.setUserId(idCounter++);

        Set<String> existingUsernames = trainerDao.findAll()
                .stream()
                .map(Trainer::getUsername)
                .collect(Collectors.toSet());

        trainer.setUsername(UserCredentialsUtil.generateUsername(
                trainer.getFirstName(),
                trainer.getLastName(),
                existingUsernames
        ));

        trainer.setPassword(UserCredentialsUtil.generatePassword());
        trainer.setActive(true);

        trainerDao.save(trainer);
        LOGGER.info("Trainer profile created: {}", trainer.getUsername());

        return trainer;
    }

    public void updateProfile(Trainer trainer) {
        trainerDao.save(trainer);
        LOGGER.info("Trainer profile updated: {}", trainer.getUserId());
    }

    public Optional<Trainer> selectProfile(Long id) {
        LOGGER.info("Selecting trainer profile: {}", id);
        return trainerDao.findById(id);
    }
}