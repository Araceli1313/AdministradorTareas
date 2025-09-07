package com.aasencio.administradortareas.services;

import com.aasencio.administradortareas.models.Task;
import com.aasencio.administradortareas.repository.TaskRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class TaskService {

    @Inject
    private TaskRepository repository;

    public List<Task> list() {
        return repository.findAll();
    }

    public void add(String description) {
        if (description == null || description.isBlank()) return;
        repository.add(new Task(description.trim()));
    }

    public void toggle(Task task) {
        if (task == null) return;
        task.setCompleted(!task.isCompleted());
        repository.update(task);
    }

    public void delete(Task task) {
        repository.remove(task);
    }
}
