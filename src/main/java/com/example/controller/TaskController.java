package com.example.taskapi.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

// Clase para representar una Tarea
class Task {
    private Long id;
    private String title;
    private String description;

    public Task(Long id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
    }

    // Getters necesarios para que se convierta a JSON
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
}

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*") // Permite peticiones desde cualquier origen
public class TaskController {

    private List<Task> tasks = new ArrayList<>();

    public TaskController() {
        // Datos de prueba iniciales
        tasks.add(new Task(1L, "Desplegar en Render", "Subir la app a Render.com"));
        tasks.add(new Task(2L, "Aprender Docker", "Crear el Dockerfile"));
    }

    @GetMapping
    public List<Task> getAllTasks() {
        return tasks;
    }

    @GetMapping("/health")
    public String healthCheck() {
        return "API funcionando correctamente!";
    }
}
