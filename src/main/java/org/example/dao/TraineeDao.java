package org.example.dao;

import org.example.model.Trainee;
import org.example.storage.InMemoryStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class TraineeDao {

    private InMemoryStorage storage;

    @Autowired
    public void setStorage(InMemoryStorage storage) {
        this.storage = storage;
    }

    public void save(Trainee trainee) {
        storage.getStorage("trainees").put(trainee.getUserId(), trainee);
    }

    public Optional<Trainee> findById(Long id) {
        return Optional.ofNullable((Trainee) storage.getStorage("trainees").get(id));
    }

    public List<Trainee> findAll() {
        return storage.getStorage("trainees")
                .values()
                .stream()
                .map(obj -> (Trainee) obj)
                .toList();
    }

    public void delete(Long id) {
        storage.getStorage("trainees").remove(id);
    }
}