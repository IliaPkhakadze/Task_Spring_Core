package org.example;

import org.example.config.AppConfig;
import org.example.facade.GymFacade;
import org.example.model.Trainee;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Starts the real Spring context, so it also checks the configuration. */
class GymApplicationTest {

    private AnnotationConfigApplicationContext context;
    private GymFacade gym;

    @BeforeEach
    void setUp() {
        context = new AnnotationConfigApplicationContext(AppConfig.class);
        gym = context.getBean(GymFacade.class);
    }

    @AfterEach
    void tearDown() {
        context.close();
    }

    @Test
    void loadsInitialDataFromFile() {
        assertEquals("John.Smith", gym.getTraineeService().selectProfile(100L).orElseThrow().getUsername());
        assertEquals("David.Brown", gym.getTrainerService().selectProfile(200L).orElseThrow().getUsername());
    }

    @Test
    void newTraineeWithTakenNameGetsUniqueUsername() {
        Trainee trainee = new Trainee();
        trainee.setFirstName("John");
        trainee.setLastName("Smith");

        Trainee created = gym.getTraineeService().createProfile(trainee);

        assertEquals("John.Smith1", created.getUsername());
        assertTrue(created.isActive());
    }

    @Test
    void deletedTraineeIsNoLongerFound() {
        gym.getTraineeService().deleteProfile(100L);

        assertTrue(gym.getTraineeService().selectProfile(100L).isEmpty());
    }
}
