package com.smita.Tasks.mappers;

import com.smita.Tasks.domain.dto.TaskDto;
import com.smita.Tasks.domain.dto.TaskListDto;
import com.smita.Tasks.domain.entities.Task;
import com.smita.Tasks.domain.entities.TaskList;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    TaskMapper INSTANCE = Mappers.getMapper(TaskMapper.class);

    // TaskList mappings
    TaskListDto taskListToDto(TaskList taskList);
    TaskList dtoToTaskList(TaskListDto taskListDto);
    List<TaskListDto> taskListsToDtos(List<TaskList> taskLists);

    // Task mappings
    @Mapping(source = "taskList.id", target = "taskListId")
    TaskDto taskToDto(Task task);

    @Mapping(source = "taskListId", target = "taskList.id")
    Task dtoToTask(TaskDto taskDto);

    List<TaskDto> tasksToDtos(List<Task> tasks);
}