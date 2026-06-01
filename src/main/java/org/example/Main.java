package org.example;

import org.example.config.AppConfig;
import org.example.facade.GymFacade;
import org.example.model.Trainee;
import org.example.model.Trainer;
import org.example.model.Training;
import org.example.model.TrainingType;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        GymFacade gymFacade = context.getBean(GymFacade.class);

        Trainee trainee = new Trainee();
        trainee.setFirstName("Ilia");
        trainee.setLastName("Pkhakadze");
        trainee.setAddress("Kutaisi");
        trainee.setDateOfBirth(LocalDate.of(2005, 1, 1));

        Trainee createdTrainee = gymFacade.getTraineeService().createProfile(trainee);

        Trainer trainer = new Trainer();
        trainer.setFirstName("Giorgi");
        trainer.setLastName("Beridze");
        trainer.setSpecialization("Fitness");

        Trainer createdTrainer = gymFacade.getTrainerService().createProfile(trainer);

        Training training = new Training();
        training.setTraineeId(createdTrainee.getUserId());
        training.setTrainerId(createdTrainer.getUserId());
        training.setTrainingName("Morning Fitness");
        training.setTrainingType(TrainingType.FITNESS);
        training.setTrainingDate(LocalDate.now());
        training.setDuration(60);

        gymFacade.getTrainingService().createTraining(training);

        System.out.println("Project works successfully!");
        System.out.println("Trainee username: " + createdTrainee.getUsername());
        System.out.println("Trainer username: " + createdTrainer.getUsername());

        context.close();
    }
}