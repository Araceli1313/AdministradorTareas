package com.aasencio.administradortareas.repository;

import com.aasencio.administradortareas.models.Task;

import java.util.List;
import java.util.Optional;

public interface TaskRepository {
    void add(Task task);
    List<Task> findAll();
    Optional<Task> findById(String id);
    void update(Task task);
    void remove(Task task);
    void deleteById(String id);
}
