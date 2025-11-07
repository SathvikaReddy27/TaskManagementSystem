package com.example.TaskManagementSystem.dto;

import com.example.TaskManagementSystem.models.Task;
import org.mapstruct.*;

@Mapper(componentModel = "spring",
nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)

public interface TaskMapper {
    @Mapping(source = "assignedUsers.employeeId",target = "employeeId")
    @Mapping(source = "project.projectId",target = "projectId")
    TaskResponseDto taskToDto(Task task);

    @Mapping(target = "assignedUsers",ignore = true)
    Task dtoToTask(TaskDto taskDto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "assignedUsers",ignore = true)
    void updateTaskFromTaskDto(TaskDto taskDto,@MappingTarget Task task);
}
