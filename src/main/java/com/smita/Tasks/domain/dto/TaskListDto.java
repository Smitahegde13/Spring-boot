package com.smita.Tasks.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskListDto {
    private Long id;
    private String title;
    private String description;
    private List<TaskDto> tasks = new ArrayList<>();
}