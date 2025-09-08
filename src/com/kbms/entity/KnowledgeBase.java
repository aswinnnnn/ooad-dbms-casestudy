package com.kbms.entity;

import java.time.LocalDateTime;

public class KnowledgeBase {
    private int kbId;
    private int projectId;
    private String title;
    private String content;
    private int createdBy;
    private LocalDateTime createdAt;

    public KnowledgeBase() {}

    public KnowledgeBase(int kbId, int projectId, String title, String content, int createdBy, LocalDateTime createdAt) {
        this.kbId = kbId;
        this.projectId = projectId;
        this.title = title;
        this.content = content;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
    }

    public int getKbId() { return kbId; }
    public void setKbId(int kbId) { this.kbId = kbId; }

    public int getProjectId() { return projectId; }
    public void setProjectId(int projectId) { this.projectId = projectId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public int getCreatedBy() { return createdBy; }
    public void setCreatedBy(int createdBy) { this.createdBy = createdBy; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
