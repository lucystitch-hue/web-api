package jp.go.test.testapi.exception;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class MessageHandle {
    private boolean success;
    private String message;
    private String uToken;
	public MessageHandle(boolean success, String message, String uToken) {
		super();
		this.success = success;
		this.message = message;
		this.uToken = uToken;
	}
	public boolean isSuccess() {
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
	public String getuToken() {
		return uToken;
	}
	public void setuToken(String uToken) {
		this.uToken = uToken;
	}
	
    

}