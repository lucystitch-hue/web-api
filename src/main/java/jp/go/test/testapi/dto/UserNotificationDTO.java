package jp.go.test.testapi.dto;

import javax.persistence.Column;

public class UserNotificationDTO {
	private String userId;
	
    private String pushId;
	  
	private String status;

	private String sendDate;
	

	public UserNotificationDTO(String userId, String pushId, String status, String sendDate) {
		super();
		this.userId = userId;
		this.pushId = pushId;
		this.status = status;
		this.sendDate = sendDate;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getPushId() {
		return pushId;
	}

	public void setPushId(String pushId) {
		this.pushId = pushId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getSendDate() {
		return sendDate;
	}

	public void setSendDate(String sendDate) {
		this.sendDate = sendDate;
	}
	
}
