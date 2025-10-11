package jp.go.test.testapi.bean;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonTypeName;

@JsonTypeName("raceinfo")
public class RaceInfoJsonBean {
	String date;
	String placeCd;
	String place;
	String coller;
	List<RaceJsonBean> races;
	
	public String getPlace() {
		return place;
	}
	public void setPlace(String place) {
		this.place = place;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public List<RaceJsonBean> getRaces() {
		return races;
	}
	public void setRaces(List<RaceJsonBean> races) {
		this.races = races;
	}
	public String getPlaceCd() {
		return placeCd;
	}
	public void setPlaceCd(String placeCd) {
		this.placeCd = placeCd;
	}
	public String getColler() {
		return coller;
	}
	public void setColler(String coller) {
		this.coller = coller;
	}

}
