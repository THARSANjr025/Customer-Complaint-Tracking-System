package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Project;
import com.examly.springapp.service.ProjectService;

@RestController
@RequestMapping("/api")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService){
        this.projectService = projectService;
    }

    @PostMapping("/projects")
    public ResponseEntity<Project> createProject(@RequestBody Project prj)
    {
        try{
            Project p = projectService.creaProject(prj);
            return ResponseEntity.status(201).body(p);
        }
        catch(Exception e){
            return ResponseEntity.status(500).build();
        }
    }
    @PutMapping("/projects/{id}")
    public ResponseEntity<Project> updateProject(@PathVariable Long id,@RequestBody Project project)
    {
        try{
            Project prj = projectService.updateProject(id, project);
            return ResponseEntity.status(HttpStatus.OK).body(prj);
        }
        catch(RuntimeException e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }

    }
    @GetMapping("/projects")
    public ResponseEntity<List<Project>> getAllUsers()
    {
      try{
          List<Project> projects = projectService.getAlpProjects();
          return ResponseEntity.status(200).body(projects);

        }
        catch(RuntimeException e)
        {
            return ResponseEntity.status(404).build();
        }
        catch(Exception e)
        {
            return ResponseEntity.status(500).build();
        }

    } 
    @GetMapping("/projects/{id}")
    public ResponseEntity<Project>getUserById(@PathVariable Long id)
    {
        try{
            Project project = projectService.getProjectById(id);
            return ResponseEntity.status(200).body(project);
        }
        catch(RuntimeException e)
        {
            return ResponseEntity.status(404).build();
        }
        catch(Exception e)
        {
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/projects/status/{status}")
    public ResponseEntity<?> getUserByStatus(@PathVariable String status)
    {
        try{
            List<Project> project = projectService.getProjectByStatus(status);
            return ResponseEntity.status(200).body(project);
        }
        catch(RuntimeException e)
        {
            return ResponseEntity.status(204).body(e.getMessage());
        }
        catch(Exception e)
        {
            return ResponseEntity.status(500).build();
        }
    }
} 
