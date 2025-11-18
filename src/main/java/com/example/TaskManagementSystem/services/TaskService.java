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

import java.util.List;

@Service
public class TaskService {
    @Autowired
    private TaskRepo taskRepo;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private ProjectRepo projectRepo;
    @Autowired
    private TaskMapper taskMapper;


    public void addTask(TaskDto taskDto) {
        Users user = userRepo.findByEmployeeId(taskDto.getEmployeeId());
        if(user==null){
            throw new RuntimeException("User not Found");
        }
        Project project = projectRepo.findByProjectId(taskDto.getProjectId());
        if(project==null){
            throw new RuntimeException("Project not Found");
        }
        Task task = taskMapper.dtoToTask(taskDto);

        task.setAssignedUsers(user);
        task.setProject(project);

//        user.getTasks().add(task);
//        project.getTasks().add(task);

        taskRepo.save(task);
    }

    public List<TaskResponseDto> getTasks() {
        return taskRepo.findAll().stream()
                .map(task -> taskMapper.taskToDto(task)).toList();
    }

    public TaskResponseDto getTaskById(Long id) {
        Task task = taskRepo.findById(id).orElse(null);
        if(task==null){
            return null;
        }
        return taskMapper.taskToDto(task);
    }

    public boolean deleteTask(Long id) {
        if(taskRepo.existsById(id)){
            taskRepo.deleteById(id);
            return true;
        }else {
            return false;
        }
    }

    @Transactional
    public void updateTask(Long id,TaskDto updatedTask) {
        Task existingTask = taskRepo.findById(id).orElseThrow(() -> new RuntimeException("Task not Found"));
        taskMapper.updateTaskFromTaskDto(updatedTask,existingTask);
        if(updatedTask.getEmployeeId()!=null){
            Users user = userRepo.findByEmployeeId(updatedTask.getEmployeeId());
            existingTask.setAssignedUsers(user);
        }
        if(updatedTask.getProjectId()!=null){
            Project project = projectRepo.findByProjectId(updatedTask.getProjectId());

            existingTask.setProject(project);
        }
        taskRepo.save(existingTask);
    }

    public List<TaskResponseDto> getMyTasks(List<Task> tasks){
        return tasks.stream().map(
                task -> taskMapper.taskToDto(task)).toList();
    }

}
