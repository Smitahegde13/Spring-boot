package com.smita.Tasks.controllers;

import com.smita.Tasks.domain.dto.TaskDto;
import com.smita.Tasks.domain.dto.TaskListDto;
import com.smita.Tasks.services.TaskListService;
import com.smita.Tasks.services.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tasklists")
@CrossOrigin(origins = "http://localhost:5173")
public class TaskListController {

    @Autowired
    private TaskListService taskListService;

    @Autowired
    private TaskService taskService;

    @GetMapping
    public List<TaskListDto> getAllTaskLists() {
        return taskListService.getAllTaskLists();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskListDto> getTaskListById(@PathVariable Long id) {
        return taskListService.getTaskListById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public TaskListDto createTaskList(@RequestBody TaskListDto taskListDto) {
        return taskListService.createTaskList(taskListDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskListDto> updateTaskList(@PathVariable Long id, @RequestBody TaskListDto taskListDto) {
        return taskListService.updateTaskList(id, taskListDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTaskList(@PathVariable Long id) {
        if (taskListService.deleteTaskList(id)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/{taskListId}/tasks")
    public ResponseEntity<List<TaskDto>> getTasksByTaskList(@PathVariable Long taskListId) {
        List<TaskDto> tasks = taskService.getTasksByTaskListId(taskListId);
        return ResponseEntity.ok(tasks);
    }
}