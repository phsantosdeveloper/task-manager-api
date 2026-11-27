package com.example.taskmanager.dtos;

import com.example.taskmanager.entities.Task;
import com.example.taskmanager.entities.enums.TaskStatus;

import java.time.Instant;

public record TaskResponseDTO(
        Long id,
        String name,
        String description,
        TaskStatus status,
        UserResponseDTO responsible,
        UserResponseDTO creator,
        Integer estimatedHours,
        Instant registrationDate,
        Instant updateDate
) {

    public TaskResponseDTO(Task task) {
        this(task.getId(), task.getName(), task.getDescription(), task.getStatus(), new UserResponseDTO(task.getResponsible()),
        new UserResponseDTO(task.getCreator()), task.getEstimatedHours(), task.getRegistrationDate(), task.getUpdateDate());
    }
}
