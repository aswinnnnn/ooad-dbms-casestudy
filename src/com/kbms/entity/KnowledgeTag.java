package com.kbms.entity;

public class KnowledgeTag {
	private int kbId;
    private int tagId;
	public KnowledgeTag(int kbId, int tagId) {
		super();
		this.kbId = kbId;
		this.tagId = tagId;
	}
	public int getKbId() {
		return kbId;
	}
	public void setKbId(int kbId) {
		this.kbId = kbId;
	}
	public int getTagId() {
		return tagId;
	}
	public void setTagId(int tagId) {
		this.tagId = tagId;
	}
	public String toString() {
        return "KnowledgeTag [kbId=" + kbId + ", tagId=" + tagId + "]";
    }
}
