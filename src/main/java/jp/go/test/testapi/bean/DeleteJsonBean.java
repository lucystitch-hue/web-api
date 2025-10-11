package jp.go.test.testapi.bean;

import com.fasterxml.jackson.annotation.JsonTypeName;

@JsonTypeName("deleteMemory")
public class DeleteJsonBean {
	private String status;

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}
