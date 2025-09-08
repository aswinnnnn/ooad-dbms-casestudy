package com.kbms.dao;

import java.sql.Connection;
import java.util.List;
import com.kbms.entity.Tag;

public interface TagDAO {
    List<Tag> getTagsByKnowledgeBase(Connection conn, int kbId);
}
