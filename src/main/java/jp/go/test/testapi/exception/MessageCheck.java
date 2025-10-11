package jp.go.test.testapi.exception;

public class MessageCheck {
	private boolean success;	
    private String message;
    private String data;
    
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

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

	public MessageCheck(boolean success, String message, String data) {
		super();
		this.success = success;
		this.message = message;
		this.data = data;
	}

	public MessageCheck() {
		// TODO Auto-generated constructor stub
	}	
    
}
