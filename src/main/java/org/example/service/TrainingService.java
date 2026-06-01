package org.example.service;

import org.example.dao.TrainingDao;
import org.example.model.Training;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TrainingService {

    private static final Logger LOGGER = LoggerFactory.getLogger(TrainingService.class);

    private TrainingDao trainingDao;
    private long idCounter = 1;

    @Autowired
    public void setTrainingDao(TrainingDao trainingDao) {
        this.trainingDao = trainingDao;
    }

    public Training createTraining(Training training) {
        training.setTrainingId(idCounter++);
        trainingDao.save(training);

        LOGGER.info("Training created: {}", training.getTrainingName());
        return training;
    }

    public Optional<Training> selectTraining(Long id) {
        LOGGER.info("Selecting training: {}", id);
        return trainingDao.findById(id);
    }
}