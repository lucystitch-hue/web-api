package jp.go.test.testapi.exception;

public class InfoSignUp {
	private String factorId;
	private String ociUserId;
	private String requestState;

	public InfoSignUp(String factorId, String ociUserId, String requestState) {
		super();
		this.factorId = factorId;
		this.ociUserId = ociUserId;
		this.requestState = requestState;
	}

	public InfoSignUp() {
		// TODO Auto-generated constructor stub
	}

	public String getFactorId() {
		return factorId;
	}

	public void setFactorId(String factorId) {
		this.factorId = factorId;
	}

	public String getOciUserId() {
		return ociUserId;
	}

	public void setOciUserId(String ociUserId) {
		this.ociUserId = ociUserId;
	}

	public String getRequestState() {
		return requestState;
	}

	public void setRequestState(String requestState) {
		this.requestState = requestState;
	}

}
