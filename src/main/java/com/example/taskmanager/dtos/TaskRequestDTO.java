package com.example.taskmanager.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record TaskRequestDTO(

        @NotBlank(message = "Name is required")
        @Size(max = 155, message = "The name must have a maximum of 155 characters")
        String name,

        @NotBlank(message = "Description is required")
        @Size(min = 10, max = 255, message = "The description must be between 10 and 255 characters long")
        String description,

        @NotNull(message = "The person in charge's ID is mandatory")
        Long responsibleId,

        @NotNull(message = "Creator ID is mandatory")
        Long creatorId,

        @NotNull(message = "Estimated hours is required")
        @Positive(message = "Estimated hours must be positive")
        Integer estimatedHours
) {
}
