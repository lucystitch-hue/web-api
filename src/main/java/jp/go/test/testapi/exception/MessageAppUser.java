package jp.go.test.testapi.exception;

import jp.go.test.testapi.dto.AppUserDto;

public class MessageAppUser {
	private boolean success;
	private String message;
	private AppUserDto data;
	
	public MessageAppUser() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public MessageAppUser(boolean success, String message, AppUserDto data) {
		super();
		this.success = success;
		this.message = message;
		this.data = data;
	}

	public boolean getSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public AppUserDto getData() {
		return data;
	}

	public void setData(AppUserDto data) {
		this.data = data;
	}
	
}
