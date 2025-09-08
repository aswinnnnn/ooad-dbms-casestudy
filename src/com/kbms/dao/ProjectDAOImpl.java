package com.kbms.dao;

import java.sql.*;
import com.kbms.entity.Project;

public class ProjectDAOImpl implements ProjectDAO {
    @Override
    public Project getProjectById(Connection conn, int projectId) {
        Project project = null;
        try {
            String sql = "SELECT * FROM Projects WHERE project_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, projectId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                project = new Project(
                    rs.getInt("project_id"),
                    rs.getString("name"),
                    rs.getString("description"),
                    rs.getDate("start_date").toLocalDate(),
                    rs.getDate("end_date").toLocalDate(),
                    rs.getString("status"),
                    rs.getInt("created_by")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return project;
    }
}
