package com.example.TaskManagementSystem.controllers;

import com.example.TaskManagementSystem.dto.ProjectDto;
import com.example.TaskManagementSystem.dto.ProjectResponseDto;
import com.example.TaskManagementSystem.services.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @PostMapping
    public ResponseEntity<String> addProject(@RequestBody ProjectDto project){
        try {
            projectService.addProject(project);
            return new ResponseEntity<>("Project Created Successfully", HttpStatus.CREATED);
        }catch (Exception e){
            return new ResponseEntity<>("Could not add project: "+e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping
    public ResponseEntity<List<ProjectResponseDto>> getProjects(){
        return new ResponseEntity<>(projectService.getProjects(),HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponseDto>  getProjectById(@PathVariable Long id){
        ProjectResponseDto project = projectService.getProjectResponseById(id);
        if(project!=null){
            return new ResponseEntity<>(project,HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateProject(@PathVariable Long id,@RequestBody ProjectDto updatedProject){
        projectService.updateProject(id,updatedProject);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProject(@PathVariable Long id){
        boolean deleted = projectService.deleteProject(id);
        if(deleted){
            return new ResponseEntity<>("Project Deleted",HttpStatus.OK);
        }else{
            return new ResponseEntity<>("Could not find Project",HttpStatus.NOT_FOUND);
        }
    }
}
