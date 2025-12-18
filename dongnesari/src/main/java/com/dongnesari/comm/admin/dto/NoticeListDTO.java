package com.dongnesari.comm.admin.dto;

import com.dongnesari.comm.util.LDTGson;
import com.google.gson.Gson;

public class NoticeListDTO {
    private Integer noticeId;
    private String categoryName;
    private String noticeTitle;
    private String admName;
    private String createAt;
    private String isUsing;

	    // Getter / Setter
	    public Integer getNoticeId() {
	        return noticeId;
	    }

	    public void setNoticeId(Integer noticeId) {
	        this.noticeId = noticeId;
	    }

	    public String getCategoryName() {
	        return categoryName;
	    }

	    public void setCategoryName(String categoryName) {
	        this.categoryName = categoryName;
	    }

	    public String getNoticeTitle() {
	        return noticeTitle;
	    }

	    public void setNoticeTitle(String noticeTitle) {
	        this.noticeTitle = noticeTitle;
	    }

	    public String getAdmName() {
	        return admName;
	    }

	    public void setAdmName(String admName) {
	        this.admName = admName;
	    }

	    public String getCreateAt() {
	        return createAt;
	    }

	    public void setCreateAt(String createAt) {
	        this.createAt = createAt;
	    }

	    public String getIsUsing() {
	        return isUsing;
	    }

	    public void setIsUsing(String isUsing) {
	        this.isUsing = isUsing;
	    }
	    
		public String debugString() {
			Gson gson = LDTGson.create();
			return gson.toJson(this);
		}
}
