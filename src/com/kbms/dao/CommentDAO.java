package com.kbms.dao;

import java.sql.Connection;
import java.util.List;
import com.kbms.entity.Comment;

public interface CommentDAO {
    List<Comment> getCommentsByKnowledgeBase(Connection conn, int kbId);
}
