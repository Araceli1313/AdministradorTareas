package com.aasencio.administradortareas.repository;

import com.aasencio.administradortareas.models.Task;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@ApplicationScoped
public class InMemoryTaskRepository implements TaskRepository {

    private final Map<String, Task> store = new ConcurrentHashMap<>();

    @Override
    public void add(Task task) {
        store.put(task.getId(), task);
    }

    @Override
    public List<Task> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Task> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public void update(Task task) {
        store.put(task.getId(), task);
    }

    @Override
    public void remove(Task task) {
        if (task != null) store.remove(task.getId());
    }

    @Override
    public void deleteById(String id) {
        store.remove(id);
    }
}
