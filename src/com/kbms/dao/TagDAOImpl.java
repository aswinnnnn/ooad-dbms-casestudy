package com.kbms.dao;

import java.sql.*;
import java.util.*;
import com.kbms.entity.Tag;

public class TagDAOImpl implements TagDAO {
    @Override
    public List<Tag> getTagsByKnowledgeBase(Connection conn, int kbId) {
        List<Tag> tags = new ArrayList<>();
        try {
            String sql = "SELECT t.tag_id, t.name FROM Tags t " +
                         "JOIN KnowledgeTags kt ON t.tag_id = kt.tag_id " +
                         "WHERE kt.kb_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, kbId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                tags.add(new Tag(rs.getInt("tag_id"), rs.getString("name")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tags;
    }
}
