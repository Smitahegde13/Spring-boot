package com.smita.Tasks.domain.dto;

import com.smita.Tasks.domain.entities.Task;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@NoArgsConstructor
@AllArgsConstructor

public class TaskDto {
    private Long id;
    private String title;
    private String description;
    private boolean completed;
    private Task.Priority priority;
    private LocalDate dueDate;
    private Long taskListId;
}