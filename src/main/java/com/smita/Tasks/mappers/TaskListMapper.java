package com.smita.Tasks.mappers;

import com.smita.Tasks.domain.dto.TaskListDto;
import com.smita.Tasks.domain.entities.TaskList;

public interface TaskListMapper {
    TaskList fromDto(TaskListDto taskListDto);

    TaskListDto toDto(TaskList taskList);
}
