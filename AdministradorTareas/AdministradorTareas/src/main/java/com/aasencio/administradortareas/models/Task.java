package com.aasencio.administradortareas.models;

import java.io.Serializable;
import java.util.UUID;

public class Task implements Serializable {
    private String id = UUID.randomUUID().toString();
    private String description;
    private boolean completed;

    public Task() {}
    public Task(String description) { this.description = description; }

    public String getId() { return id; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }
}
