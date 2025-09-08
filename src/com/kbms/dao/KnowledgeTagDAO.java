package com.kbms.dao;

import java.sql.Connection;
import java.util.List;
import com.kbms.entity.Tag;

public interface KnowledgeTagDAO {
	void assignTagToKB(Connection connection, int kbId, int tagId);

	List<Tag> getTagsForKB(Connection connection, int kbId);
}