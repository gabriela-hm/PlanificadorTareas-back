package com.planificador.tareas.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;

public class TaksRequest {
    @NotBlank(message = "El nombre de la tarea es obligatorio")
    private String name;

    private String description;

    @NotNull(message = "La fecha de entrega es obligatoria")
    private LocalDate dueDate;

    @NotBlank(message = "La categoría es obligatoria")
    private String categoria;

    @NotBlank(message = "La prioridad es obligatoria")
    @Pattern(
            regexp = "alta|media|baja",
            message = "La prioridad debe ser alta, media o baja"
    )
    private String prioridad;

    @Pattern(
            regexp = "PENDIENTE|COMPLETADA",
            message = "El estado no es válido"
    )
    private String status;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
