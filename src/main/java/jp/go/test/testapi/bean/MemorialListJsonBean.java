package jp.go.test.testapi.bean;

import com.fasterxml.jackson.annotation.JsonTypeName;

@JsonTypeName("MemorialList")
public class MemorialListJsonBean {
	String UserId;
	String memorialId;
	String date;
	String place;
	String raceNo;
	String name;
	String grade;
	
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getPlace() {
		return place;
	}
	public void setPlace(String place) {
		this.place = place;
	}
	public String getRaceNo() {
		return raceNo;
	}
	public void setRaceNo(String raceNo) {
		this.raceNo = raceNo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getGrade() {
		return grade;
	}
	public void setGrade(String grade) {
		this.grade = grade;
	}
	public String getMemorialId() {
		return memorialId;
	}
	public void setMemorialId(String memorialId) {
		this.memorialId = memorialId;
	}
	public String getUserId() {
		return UserId;
	}
	public void setUserId(String userId) {
		UserId = userId;
	}
}
