package com.kbms.service;

import java.sql.Connection;
import java.util.List;
import java.util.Scanner;

import com.kbms.dao.*;
import com.kbms.dbconnection.DBConnection;
import com.kbms.entity.*;

public class ProjectServiceImpl implements ProjectService {
    @Override
    public void showProjectDetailsById() {
        Scanner scanner = new Scanner(System.in);
        Connection conn = DBConnection.getConnection();

        System.out.print("Enter Project ID: ");
        int projectId = scanner.nextInt();

        ProjectDAO projectDAO = new ProjectDAOImpl();
        KnowledgeBaseDAO kbDAO = new KnowledgeBaseDAOImpl();
        TagDAO tagDAO = new TagDAOImpl();
        CommentDAO commentDAO = new CommentDAOImpl();

        Project project = projectDAO.getProjectById(conn, projectId);
        if (project == null) {
            System.out.println("Project not found.");
            return;
        }

        System.out.println("===== Project Details =====");
        System.out.println("ID: " + project.getProjectId());
        System.out.println("Name: " + project.getName());
        System.out.println("Description: " + project.getDescription());
        System.out.println("Status: " + project.getStatus());
        System.out.println("Start Date: " + project.getStartDate());
        System.out.println("End Date: " + project.getEndDate());
        System.out.println();

        List<KnowledgeBase> kbList = kbDAO.getKnowledgeBaseByProject(conn, projectId);
        for (KnowledgeBase kb : kbList) {
            System.out.println(">> KB Title: " + kb.getTitle());
            System.out.println("Content: " + kb.getContent());

            List<Tag> tags = tagDAO.getTagsByKnowledgeBase(conn, kb.getKbId());
            System.out.print("Tags: ");
            for (Tag t : tags) {
                System.out.print(t.getName() + " ");
            }
            System.out.println();

            List<Comment> comments = commentDAO.getCommentsByKnowledgeBase(conn, kb.getKbId());
            for (Comment c : comments) {
                System.out.println("   [Comment] " + c.getContent() + " (by Emp " + c.getEmployeeId() + ")");
            }
            System.out.println("-------------------------------------------------");
        }
    }
}
