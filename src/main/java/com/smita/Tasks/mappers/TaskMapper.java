package com.smita.Tasks.mappers;

import com.smita.Tasks.domain.dto.TaskDto;
import com.smita.Tasks.domain.entities.Task;

public interface TaskMapper {
    Task fromDto(TaskDto taskDto);

    TaskDto toDto(Task task);
}
