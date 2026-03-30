package com.example.demo.controller;


import com.example.demo.dto.ProjectRequest;
import com.example.demo.entity.Project;
import com.example.demo.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping
    public Project create(@RequestBody ProjectRequest request) {
        return projectService.createProject(
                request.getName(),
                request.getDescription(),
                request.getCompanyId()
        );
    }

    @GetMapping("/{companyId}")
    public List<Project> getAll(@PathVariable Long companyId) {
        return projectService.getCompanyProjects(companyId);
    }
}
