package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;


import org.springframework.stereotype.Service;

import com.examly.springapp.model.Project;
import com.examly.springapp.repository.ProjectRepo;

@Service
public class ProjectService {
    
    private final ProjectRepo repo;

    public ProjectService(ProjectRepo repo){
        this.repo=repo;

    }
    public Project creaProject(Project p)
    {
        return repo.save(p);
    }
    public Project updateProject(Long id, Project prj)
    {
        Project existingProject = repo.findById(id).orElseThrow(()->new RuntimeException("NOT FOUND"));
        existingProject.setProjectName(prj.getProjectName());
        existingProject.setDescription(prj.getDescription());
        existingProject.setStatus(prj.getStatus());
        return repo.save(existingProject);
    }
    public List<Project> getAlpProjects()
    {
        List<Project> prj = repo.findAll();
        if(prj.isEmpty()){
            throw new RuntimeException("Not Found");
        }
        return prj;
        
    }
    public Project getProjectById(Long id)
    {
        Optional<Project> u= repo.findById(id);
        if(!u.isPresent())
        {
            throw new RuntimeException("Not Found");
        }
        return u.get();
    }
    public List<Project> getProjectByStatus(String status)
    {
        List<Project> u= repo.findByStatus(status);
        if(u.isEmpty())
        {
            throw new RuntimeException("No projects found with status: "+status);
        }
        return u;
    }
}
