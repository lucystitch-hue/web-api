package jp.go.test.testapi.bean;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonTypeName;

@JsonTypeName("user")
public class UserJsonBean {
	private String siteUserId;
	private String parsNo;
	private String pinCode;
	private String numOfTopics;
	
	private List<String> memories;
	
	public String getSiteUserId() {
		return siteUserId;
	}
	public void setSiteUserId(String siteUserId) {
		this.siteUserId = siteUserId;
	}
	public String getParsNo() {
		return parsNo;
	}
	public void setParsNo(String parsNo) {
		this.parsNo = parsNo;
	}
	public String getPinCode() {
		return pinCode;
	}
	public void setPinCode(String pinCode) {
		this.pinCode = pinCode;
	}
	public List<String> getMemories() {
		return memories;
	}
	public void setMemories(List<String> memories) {
		this.memories = memories;
	}
	public String getNumOfTopics() {
		return numOfTopics;
	}
	public void setNumOfTopics(String numOfTopics) {
		this.numOfTopics = numOfTopics;
	}
	
}
