package com.kbms.dao;

import java.sql.*;
import java.util.*;
import com.kbms.entity.KnowledgeBase;

public class KnowledgeBaseDAOImpl implements KnowledgeBaseDAO {
    @Override
    public List<KnowledgeBase> getKnowledgeBaseByProject(Connection conn, int projectId) {
        List<KnowledgeBase> list = new ArrayList<>();
        try {
            String sql = "select * FROM KnowledgeBase where project_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, projectId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new KnowledgeBase(
                    rs.getInt("kb_id"),
                    rs.getInt("project_id"),
                    rs.getString("title"),
                    rs.getString("content"),
                    rs.getInt("created_by"),
                    rs.getTimestamp("created_at").toLocalDateTime()
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
