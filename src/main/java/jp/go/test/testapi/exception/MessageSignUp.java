package jp.go.test.testapi.exception;

import java.util.Map;

import lombok.Data;

public class MessageSignUp {
	private boolean success;
	private String status;
    private String message;
    private InfoSignUp data;

    
	public MessageSignUp() {
		// TODO Auto-generated constructor stub
	}
	
	public MessageSignUp(boolean success, String status, String message, InfoSignUp data) {
		super();
		this.success = success;
		this.status = status;
		this.message = message;
		this.data = data;
	}

	public boolean getSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public InfoSignUp getData() {
		return data;
	}

	public void setData(InfoSignUp data) {
		this.data = data;
	}
	
}
