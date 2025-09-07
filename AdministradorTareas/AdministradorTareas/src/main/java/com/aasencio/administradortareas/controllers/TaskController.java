package com.aasencio.administradortareas.controllers;

import com.aasencio.administradortareas.models.Task;
import com.aasencio.administradortareas.services.TaskService;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;

import java.io.Serializable;
import java.util.List;

@Named("taskController")          // <— nombre que usa la vista
@SessionScoped                   // <— vida de sesión
public class TaskController implements Serializable {

    private String newDescription;
    private Task selected;       // <— para el confirm dialog

    @Inject
    private TaskService taskService;

    // Acciones
    public void add() {
        String d = newDescription == null ? "" : newDescription.trim();
        if (d.isBlank()) {
            growl(FacesMessage.SEVERITY_WARN, "Título requerido", "Escribe una tarea.");
            return;
        }
        taskService.add(d);
        newDescription = null;
        growl(FacesMessage.SEVERITY_INFO, "Tarea agregada", "Se agregó correctamente.");
    }

    public void toggle(Task t) {
        if (t == null) return;
        taskService.toggle(t);
        growl(FacesMessage.SEVERITY_INFO, "Estado actualizado", "La tarea cambió su estado.");
    }

    public void delete(Task t) {
        if (t == null) return; // botón “limpiar sesión” te pasa null
        taskService.delete(t);
        growl(FacesMessage.SEVERITY_INFO, "Eliminada", "La tarea fue eliminada.");
    }

    private void growl(FacesMessage.Severity sev, String s, String d) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(sev, s, d));
    }

    // Getters/setters expuestos a JSF
    public List<Task> getTasks() { return taskService.list(); }
    public String getNewDescription() { return newDescription; }
    public void setNewDescription(String newDescription) { this.newDescription = newDescription; }
    public Task getSelected() { return selected; }
    public void setSelected(Task selected) { this.selected = selected; }
}
