package com.example.TaskManagementSystem.dto;


import com.example.TaskManagementSystem.models.Project;
import org.mapstruct.*;

@Mapper(componentModel = "spring",
        uses = {TaskMapper.class},
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ProjectMapper {
    ProjectResponseDto projectToDto(Project project);
    Project dtoToProject(ProjectDto projectDto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "tasks",ignore = true)
    void updateFromProjectDto(ProjectDto projectDto,@MappingTarget Project project);
}
