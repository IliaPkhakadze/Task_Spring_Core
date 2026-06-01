package org.example.storage;

import org.example.model.Trainee;
import org.example.model.Trainer;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;

@Component
public class StorageInitializer implements BeanPostProcessor {

    @Value("${storage.init.file:initial-data.txt}")
    private String fileName;

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        if (bean instanceof InMemoryStorage storage) {
            loadInitialData(storage);
        }
        return bean;
    }

    private void loadInitialData(InMemoryStorage storage) {
        try {
            ClassPathResource resource = new ClassPathResource(fileName);

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(resource.getInputStream()))) {

                String line;

                while ((line = reader.readLine()) != null) {
                    String[] data = line.split(",");

                    if (data[0].equalsIgnoreCase("trainee")) {
                        Trainee trainee = new Trainee();
                        trainee.setUserId(Long.parseLong(data[1]));
                        trainee.setFirstName(data[2]);
                        trainee.setLastName(data[3]);
                        trainee.setUsername(data[2] + "." + data[3]);
                        trainee.setPassword("default123");
                        trainee.setActive(true);

                        storage.getStorage("trainees").put(trainee.getUserId(), trainee);
                    }

                    if (data[0].equalsIgnoreCase("trainer")) {
                        Trainer trainer = new Trainer();
                        trainer.setUserId(Long.parseLong(data[1]));
                        trainer.setFirstName(data[2]);
                        trainer.setLastName(data[3]);
                        trainer.setUsername(data[2] + "." + data[3]);
                        trainer.setPassword("default123");
                        trainer.setActive(true);
                        trainer.setSpecialization(data[4]);

                        storage.getStorage("trainers").put(trainer.getUserId(), trainer);
                    }
                }
            }

            System.out.println("Initial data loaded successfully.");

        } catch (Exception e) {
            System.out.println("Initial data was not loaded: " + e.getMessage());
        }
    }
}