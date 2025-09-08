package com.kbms.dao;

import java.sql.Connection;
import java.util.List;
import com.kbms.entity.KnowledgeBase;

public interface KnowledgeBaseDAO {
    List<KnowledgeBase> getKnowledgeBaseByProject(Connection conn, int projectId);
}
