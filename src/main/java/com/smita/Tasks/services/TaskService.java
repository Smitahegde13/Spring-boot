package com.smita.Tasks.services;

import com.smita.Tasks.domain.dto.TaskDto;
import com.smita.Tasks.domain.entities.Task;
import com.smita.Tasks.domain.entities.TaskList;
import com.smita.Tasks.mappers.TaskMapper;
import com.smita.Tasks.repositories.TaskListRepository;
import com.smita.Tasks.repositories.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private TaskListRepository taskListRepository;

    @Autowired
    private TaskMapper taskMapper;

    public List<TaskDto> getTasksByTaskListId(Long taskListId) {
        List<Task> tasks = taskRepository.findByTaskListId(taskListId);
        return taskMapper.tasksToDtos(tasks);
    }

    public Optional<TaskDto> createTask(Long taskListId, TaskDto taskDto) {
        return taskListRepository.findById(taskListId)
                .map(taskList -> {
                    Task task = taskMapper.dtoToTask(taskDto);
                    task.setTaskList(taskList);
                    Task savedTask = taskRepository.save(task);
                    return taskMapper.taskToDto(savedTask);
                });
    }

    public Optional<TaskDto> updateTask(Long id, TaskDto taskDto) {
        return taskRepository.findById(id)
                .map(existingTask -> {
                    existingTask.setTitle(taskDto.getTitle());
                    existingTask.setDescription(taskDto.getDescription());
                    existingTask.setCompleted(taskDto.isCompleted());
                    existingTask.setPriority(taskDto.getPriority());
                    existingTask.setDueDate(taskDto.getDueDate());
                    Task updatedTask = taskRepository.save(existingTask);
                    return taskMapper.taskToDto(updatedTask);
                });
    }

    public boolean deleteTask(Long id) {
        if (taskRepository.existsById(id)) {
            taskRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<TaskDto> toggleTaskCompletion(Long id) {
        return taskRepository.findById(id)
                .map(task -> {
                    task.setCompleted(!task.isCompleted());
                    Task updatedTask = taskRepository.save(task);
                    return taskMapper.taskToDto(updatedTask);
                });
    }
}