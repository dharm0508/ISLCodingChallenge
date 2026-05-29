package com.example.isl.test.task.management.model;


import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record TaskRequestDTO(
        @NotBlank(message = "Title is mandatory") String title,
        String description,
        TaskStatus status,
        @NotNull(message = "Due date is mandatory")
        @FutureOrPresent(message = "Due date must be today or in the future") LocalDate dueDate
) {}
