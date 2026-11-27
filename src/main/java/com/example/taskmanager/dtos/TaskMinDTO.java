package com.example.taskmanager.dtos;

import com.example.taskmanager.entities.Task;
import com.example.taskmanager.entities.enums.TaskStatus;

import java.time.Instant;

public record TaskMinDTO(
        Long id,
        String name,
        TaskStatus status,
        UserResponseDTO responsible,
        UserResponseDTO creator,
        Integer estimatedHours,
        Instant registrationDate,
        Instant updateDate
) {

    public TaskMinDTO(Task task) {
        this(task.getId(), task.getName(), task.getStatus(), new UserResponseDTO(task.getResponsible()),
                new UserResponseDTO(task.getCreator()), task.getEstimatedHours(), task.getRegistrationDate(), task.getUpdateDate());
    }
}
