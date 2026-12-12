package com.planificador.tareas.dto.request;

import jakarta.validation.constraints.NotBlank;

public class SubTaskRequest {
    @NotBlank(message = "El nombre de la subtarea es obligatorio")
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
