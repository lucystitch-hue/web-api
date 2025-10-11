package jp.go.test.testapi.exception;

import java.util.Map;

public class MessageDataExpire {
	private boolean success;
    private String expiredAt;
	private String message;
    private Map<String,Object> data;

	public MessageDataExpire(boolean success, String expiredAt, String message, Map<String, Object> data) {
		this.success = success;
		this.expiredAt = expiredAt;
		this.message = message;
		this.data = data;
	}

	public MessageDataExpire() {
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getExpiredAt() {
		return expiredAt;
	}

	public void setExpiredAt(String expiredAt) {
		this.expiredAt = expiredAt;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public Map<String, Object> getData() {
		return data;
	}

	public void setData(Map<String, Object> data) {
		this.data = data;
	}
}
