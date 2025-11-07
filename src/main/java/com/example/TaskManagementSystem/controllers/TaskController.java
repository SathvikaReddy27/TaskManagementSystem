package com.example.TaskManagementSystem.controllers;

import com.example.TaskManagementSystem.dto.TaskDto;
import com.example.TaskManagementSystem.dto.TaskResponseDto;
import com.example.TaskManagementSystem.models.Users;
import com.example.TaskManagementSystem.repositories.UserRepo;
import com.example.TaskManagementSystem.services.TaskService;
import com.example.TaskManagementSystem.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    @Autowired
    private TaskService taskService;
    @Autowired
    private UserService userService;
    @Autowired
    private UserRepo userRepo;

    @PostMapping("/assign")
    public ResponseEntity<String> addTask(@RequestBody TaskDto task){
        try{
            taskService.addTask(task);
            return new ResponseEntity<>("Task Created Successfully",HttpStatus.CREATED);
        }catch (Exception e){
            return new ResponseEntity<>("Failed adding task due to "+e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping
    public ResponseEntity<List<TaskResponseDto>> getTasks(){
        return new ResponseEntity<>(taskService.getTasks(),HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDto> getTaskById(@PathVariable Long id){
        TaskResponseDto task = taskService.getTaskById(id);
        if(task!=null){
            return new ResponseEntity<>(task,HttpStatus.OK);
        }else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTask(@PathVariable Long id) {
        boolean deleted = taskService.deleteTask(id);
        if (deleted) {
            return new ResponseEntity<>("Task has been deleted successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Task not found", HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateTask(@PathVariable Long id,@RequestBody TaskDto updatedTask){
        taskService.updateTask(id,updatedTask);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/my_tasks")
    public ResponseEntity<List<TaskResponseDto>> getMyTasks(Authentication authentication){
        String empId = authentication.getName();
        Users user = userRepo.findByEmployeeId(empId);
        return new ResponseEntity<>(taskService.getMyTasks(user.getTasks()),HttpStatus.OK);
    }
}
