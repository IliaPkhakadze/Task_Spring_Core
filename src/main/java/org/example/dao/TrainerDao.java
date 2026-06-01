package org.example.dao;

import org.example.model.Trainer;
import org.example.storage.InMemoryStorage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class TrainerDao {

    private InMemoryStorage storage;

    @Autowired
    public void setStorage(InMemoryStorage storage) {
        this.storage = storage;
    }

    public void save(Trainer trainer) {
        storage.getStorage("trainers").put(trainer.getUserId(), trainer);
    }

    public Optional<Trainer> findById(Long id) {
        return Optional.ofNullable((Trainer) storage.getStorage("trainers").get(id));
    }

    public List<Trainer> findAll() {
        return storage.getStorage("trainers")
                .values()
                .stream()
                .map(obj -> (Trainer) obj)
                .toList();
    }
}