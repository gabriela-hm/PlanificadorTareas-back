package com.planificador.tareas.service;

import com.planificador.tareas.repository.SubtaskRepository;
import com.planificador.tareas.repository.TaskRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import com.planificador.tareas.dto.response.TaskResponse;
import com.planificador.tareas.dto.response.SubtaskResponse;
import com.planificador.tareas.entity.Task;
import com.planificador.tareas.entity.Subtask;

import java.util.List;
@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final SubtaskRepository subtaskRepository;

    public TaskService(
            TaskRepository taskRepository,
            SubtaskRepository subtaskRepository) {
        this.taskRepository = taskRepository;
        this.subtaskRepository = subtaskRepository;
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> getAllTask() {
        return taskRepository.findAll()
                .stream()
                .map(this::convertirAResponse)
                .toList();
    }

    private TaskResponse convertirAResponse(Task task) {

        TaskResponse response = new TaskResponse();

        response.setId(task.getId());
        response.setName(task.getName());
        response.setDescription(task.getDescription());
        response.setDueDate(task.getDueDate());
        response.setStatus(task.getStatus());
        response.setCategoria(task.getCategoria());
        response.setPrioridad(task.getPrioridad());

        List<SubtaskResponse> subtareas = task.getSubtasks()
                .stream()
                .map(subtask -> {
                    SubtaskResponse subtaskResponse = new SubtaskResponse();

                    subtaskResponse.setId(subtask.getId());
                    subtaskResponse.setName(subtask.getName());
                    subtaskResponse.setCompleted(subtask.isCompleted());
                    subtaskResponse.setPosition(subtask.getPosition());

                    return subtaskResponse;
                })
                .toList();

        response.setSubtasks(subtareas);

        return response;
    }
}
