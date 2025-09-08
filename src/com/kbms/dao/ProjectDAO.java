package com.kbms.dao;

import java.sql.Connection;
import com.kbms.entity.Project;

public interface ProjectDAO {
    Project getProjectById(Connection conn, int projectId);
}
