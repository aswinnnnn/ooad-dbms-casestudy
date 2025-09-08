package com.kbms.dao;

import java.sql.*;
import java.util.*;
import com.kbms.entity.Comment;

public class CommentDAOImpl implements CommentDAO {
    @Override
    public List<Comment> getCommentsByKnowledgeBase(Connection conn, int kbId) {
        List<Comment> comments = new ArrayList<>();
        try {
            String sql = "select * FROM comments where kb_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, kbId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                comments.add(new Comment(
                    rs.getInt("comment_id"),
                    rs.getInt("kb_id"),
                    rs.getInt("employee_id"),
                    rs.getString("content"),
                    rs.getTimestamp("created_at").toLocalDateTime()
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return comments;
    }
}
