package com.smita.Tasks.controllers;

import com.smita.Tasks.domain.dto.TaskListDto;
import com.smita.Tasks.mappers.TaskListMapper;
import com.smita.Tasks.services.TaskListService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path="/task-lists")
public class TaskListController {

    private final TaskListService taskListService;
    private final TaskListMapper taskListMapper;

    public TaskListController(TaskListService taskListService, TaskListMapper taskListMapper) {
        this.taskListService = taskListService;
        this.taskListMapper = taskListMapper;
    }

    @GetMapping
    public List<TaskListDto> listTaskLists(){
        //here we are converting the List of taskLists to TaskListDto
        return taskListService.listTaskLists()
                .stream().map(taskListMapper::toDto)
                .toList();
    }

}
