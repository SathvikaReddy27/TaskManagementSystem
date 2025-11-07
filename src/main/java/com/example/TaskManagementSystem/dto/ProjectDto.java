package com.example.TaskManagementSystem.dto;

import lombok.Data;

import java.util.List;

@Data
public class ProjectDto {
    private String projectId;
    private String projectName;
    private String description;
    private List<TaskDto> tasks;
}
