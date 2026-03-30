package com.example.demo.service;


import com.example.demo.entity.Project;
import com.example.demo.repository.AuditLogRepository;
import com.example.demo.repository.ProjectRepository;
import com.example.demo.repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final CompanyRepository companyRepository;
    private final AuditLogService auditLogService;

    public Project createProject(String name, String description, Long companyId) {
        Project project = Project.builder()
                .name(name)
                .description(description)
                .company(companyRepository.getReferenceById(companyId))
                .build();
        auditLogService.log("CREATE_PROJECT", "Project", project.getId(), "Name: " + name);
        return projectRepository.save(project);
    }

    public List<Project> getCompanyProjects(Long companyId) {
        return projectRepository.findAllByCompanyId(companyId);
    }
}
