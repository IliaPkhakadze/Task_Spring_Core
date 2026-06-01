package org.example.dao;

import org.example.model.Training;
import org.example.storage.InMemoryStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class TrainingDao {

    private InMemoryStorage storage;

    @Autowired
    public void setStorage(InMemoryStorage storage) {
        this.storage = storage;
    }

    public void save(Training training) {
        storage.getStorage("trainings").put(training.getTrainingId(), training);
    }

    public Optional<Training> findById(Long id) {
        return Optional.ofNullable((Training) storage.getStorage("trainings").get(id));
    }

    public List<Training> findAll() {
        return storage.getStorage("trainings")
                .values()
                .stream()
                .map(obj -> (Training) obj)
                .toList();
    }
}