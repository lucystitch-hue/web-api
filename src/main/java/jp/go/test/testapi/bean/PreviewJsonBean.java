package jp.go.test.testapi.bean;

import com.fasterxml.jackson.annotation.JsonTypeName;

@JsonTypeName("viewMemory")
public class PreviewJsonBean {
	private String memorialId;
	private String image;
	private String status;
	private String couse;
	private String regDate;
	
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getCouse() {
		return couse;
	}
	public void setCouse(String couse) {
		this.couse = couse;
	}
	public String getMemorialId() {
		return memorialId;
	}
	public void setMemorialId(String memorialId) {
		this.memorialId = memorialId;
	}
	public String getImage() {
		return image;
	}
	public void setImage(String image) {
		this.image = image;
	}
	public String getRegDate() {
		return regDate;
	}

	public void setRegDate(String regDate) {
		this.regDate = regDate;
	}
}
