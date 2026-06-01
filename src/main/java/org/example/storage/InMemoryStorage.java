package org.example.storage;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class InMemoryStorage {

    private final Map<String, Map<Long, Object>> storage = new HashMap<>();

    public InMemoryStorage() {
        storage.put("trainees", new HashMap<>());
        storage.put("trainers", new HashMap<>());
        storage.put("trainings", new HashMap<>());
    }

    public Map<Long, Object> getStorage(String namespace) {
        return storage.get(namespace);
    }
}