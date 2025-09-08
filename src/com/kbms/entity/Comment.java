package com.kbms.entity;

import java.time.LocalDateTime;

public class Comment {
	private int commentId;
	private int kbId;
	private int employeeId;
	private String content;
	private LocalDateTime createdAt;

	public Comment() {
	}

	public Comment(int commentId, int kbId, int employeeId, String content, LocalDateTime createdAt) {
		this.commentId = commentId;
		this.kbId = kbId;
		this.employeeId = employeeId;
		this.content = content;
		this.createdAt = createdAt;
	}

	public int getCommentId() {
		return commentId;
	}

	public void setCommentId(int commentId) {
		this.commentId = commentId;
	}

	public int getKbId() {
		return kbId;
	}

	public void setKbId(int kbId) {
		this.kbId = kbId;
	}

	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
}
