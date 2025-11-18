package com.example.TaskManagementSystem.services;

import com.example.TaskManagementSystem.dto.*;
import com.example.TaskManagementSystem.models.Project;
import com.example.TaskManagementSystem.models.Task;
import com.example.TaskManagementSystem.models.Users;
import com.example.TaskManagementSystem.repositories.ProjectRepo;
import com.example.TaskManagementSystem.repositories.TaskRepo;
import com.example.TaskManagementSystem.repositories.UserRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepo projectRepo;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private TaskRepo taskRepo;
    @Autowired
    private ProjectMapper projectMapper;
    @Autowired
    private TaskMapper taskMapper;

    public void addProject(ProjectDto projectDto) {
        Project project = projectMapper.dtoToProject(projectDto);
        List<Task> tasks = new ArrayList<>();
        if(projectDto.getTasks()!=null){
            for(TaskDto taskDto : projectDto.getTasks()) {
                Task task = taskMapper.dtoToTask(taskDto);
                task.setProject(project);
                if (taskDto.getEmployeeId() != null) {
                    Users user = userRepo.findByEmployeeId(taskDto.getEmployeeId());
                    if (user != null) {
                        task.setAssignedUsers(user);
                    }
                }
                tasks.add(task);
            }
        }
        project.setTasks(tasks);
        projectRepo.save(project);
    }

    public List<ProjectResponseDto> getProjects(){
        return projectRepo.findAll().stream().map(
                project -> projectMapper.projectToDto(project)).toList();
    }

    public ProjectResponseDto getProjectResponseById(Long id) {
        Project project = projectRepo.findById(id).orElse(null);
        if(project==null){
            return null;
        }
        return projectMapper.projectToDto(project);
    }

    @Transactional
    public void updateProject(Long id,ProjectDto updatedProject) {
        Project existingProject = projectRepo.findById(id).orElseThrow(()->new RuntimeException("Project not Found"));
        projectMapper.updateFromProjectDto(updatedProject,existingProject);
        System.out.println(updatedProject.getTasks());

        if(updatedProject.getTasks()!=null){
            List<Task> updatedTasks = new ArrayList<>();
            for(TaskDto taskDto : updatedProject.getTasks()){
                Task task;
                if(taskDto.getTaskId()!=null){
                    task = taskRepo.findByTaskId(taskDto.getTaskId());
                    if(task!=null){
                        taskMapper.updateTaskFromTaskDto(taskDto,task);
                    }
                }else {
                    task=taskMapper.dtoToTask(taskDto);
                }
                task.setProject(existingProject);
                if(taskDto.getEmployeeId()!=null){
                    Users user = userRepo.findByEmployeeId(taskDto.getEmployeeId());
                    if(user!=null){
                        task.setAssignedUsers(user);
                    }else {
                        throw new RuntimeException("usr not present");
                    }
                }
                updatedTasks.add(task);
            }
            existingProject.getTasks().clear();
            existingProject.getTasks().addAll(updatedTasks);
        }
        projectRepo.save(existingProject);
    }

    @Transactional
    public boolean deleteProject(Long id) {
        Project project = projectRepo.findById(id).orElse(null);
        if(project!=null){
            projectRepo.delete(project);
            return true;
        }else{
            return false;
        }
    }
}
