package com.kbms.utility;

import com.kbms.service.ProjectService;
import com.kbms.service.ProjectServiceImpl;

public class KnowledgeBaseApp {
    public static void main(String[] args) {
        ProjectService projectService = new ProjectServiceImpl();
        projectService.showProjectDetailsById();
    }
}
