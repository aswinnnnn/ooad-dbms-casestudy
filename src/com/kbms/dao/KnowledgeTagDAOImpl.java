package com.kbms.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.kbms.entity.Tag;

public class KnowledgeTagDAOImpl implements KnowledgeTagDAO {
	@Override
	public void assignTagToKB(Connection connection, int kbId, int tagId) {
		String sql = "insert into KnowledgeTags(kb_id,tag_id) values(?,?)";
		try (PreparedStatement ps = connection.prepareStatement(sql)) {
			ps.setInt(1, kbId);
			ps.setInt(2, tagId);
			ps.executeUpdate();
			System.out.println("Tag assigned to KB.");
		} catch (SQLException e) {
			if (e.getErrorCode() == 1062)
				System.out.println("Tag already assigned to this KB.");
			else
				e.printStackTrace();
		}
	}

	@Override
	public List<Tag> getTagsForKB(Connection connection, int kbId) {
		List<Tag> list = new ArrayList<>();
		String sql = "select t.tag_id, t.name from Tags t join KnowledgeTags kt on t.tag_id = kt.tag_id where kt.kb_id = ?";
		try (PreparedStatement ps = connection.prepareStatement(sql)) {
			ps.setInt(1, kbId);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next())
					list.add(new Tag(rs.getInt("tag_id"), rs.getString("name")));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
}