package com.smita.Tasks.services;

import com.smita.Tasks.domain.dto.TaskListDto;
import com.smita.Tasks.domain.entities.TaskList;
import com.smita.Tasks.mappers.TaskMapper;
import com.smita.Tasks.repositories.TaskListRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TaskListService {

    @Autowired
    private TaskListRepository taskListRepository;

    @Autowired
    private TaskMapper taskMapper;

    public List<TaskListDto> getAllTaskLists() {
        List<TaskList> taskLists = taskListRepository.findAll();
        return taskMapper.taskListsToDtos(taskLists);
    }

    public Optional<TaskListDto> getTaskListById(Long id) {
        return taskListRepository.findById(id)
                .map(taskMapper::taskListToDto);
    }

    public TaskListDto createTaskList(TaskListDto taskListDto) {
        TaskList taskList = taskMapper.dtoToTaskList(taskListDto);
        TaskList savedTaskList = taskListRepository.save(taskList);
        return taskMapper.taskListToDto(savedTaskList);
    }

    public Optional<TaskListDto> updateTaskList(Long id, TaskListDto taskListDto) {
        return taskListRepository.findById(id)
                .map(existingTaskList -> {
                    existingTaskList.setTitle(taskListDto.getTitle());
                    existingTaskList.setDescription(taskListDto.getDescription());
                    TaskList updatedTaskList = taskListRepository.save(existingTaskList);
                    return taskMapper.taskListToDto(updatedTaskList);
                });
    }

    public boolean deleteTaskList(Long id) {
        if (taskListRepository.existsById(id)) {
            taskListRepository.deleteById(id);
            return true;
        }
        return false;
    }
}