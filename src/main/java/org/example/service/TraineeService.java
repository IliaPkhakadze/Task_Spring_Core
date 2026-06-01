package org.example.service;

import org.example.dao.TraineeDao;
import org.example.model.Trainee;
import org.example.util.UserCredentialsUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class TraineeService {

    private static final Logger LOGGER = LoggerFactory.getLogger(TraineeService.class);

    private TraineeDao traineeDao;
    private long idCounter = 1;

    @Autowired
    public void setTraineeDao(TraineeDao traineeDao) {
        this.traineeDao = traineeDao;
    }

    public Trainee createProfile(Trainee trainee) {
        trainee.setUserId(idCounter++);

        Set<String> existingUsernames = traineeDao.findAll()
                .stream()
                .map(Trainee::getUsername)
                .collect(Collectors.toSet());

        trainee.setUsername(UserCredentialsUtil.generateUsername(
                trainee.getFirstName(),
                trainee.getLastName(),
                existingUsernames
        ));

        trainee.setPassword(UserCredentialsUtil.generatePassword());
        trainee.setActive(true);

        traineeDao.save(trainee);
        LOGGER.info("Trainee profile created: {}", trainee.getUsername());

        return trainee;
    }

    public void updateProfile(Trainee trainee) {
        traineeDao.save(trainee);
        LOGGER.info("Trainee profile updated: {}", trainee.getUserId());
    }

    public void deleteProfile(Long id) {
        traineeDao.delete(id);
        LOGGER.info("Trainee profile deleted: {}", id);
    }

    public Optional<Trainee> selectProfile(Long id) {
        LOGGER.info("Selecting trainee profile: {}", id);
        return traineeDao.findById(id);
    }
}