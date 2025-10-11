package jp.go.test.testapi.bean;

import com.fasterxml.jackson.annotation.JsonTypeName;

@JsonTypeName("oshiKishu")
public class OshiKishuJsonBean {
	String joccode; // Jockey code
	String jon; // Jockey name
	String initial; // First character of furigana in Japanese syllabary order
	String masflg; // Registration deletion flag
	String joewkb; // East-West division code
	String url; // "URL"
	String param; // "POST parameter"
	String torokuzumi; // "Already registered"

	public String getJoccode() {
		return joccode;
	}

	public void setJoccode(String joccode) {
		this.joccode = joccode;
	}

	public String getJon() {
		return jon;
	}

	public void setJon(String jon) {
		this.jon = jon;
	}

	public String getMasflg() {
		return masflg;
	}

	public void setMasflg(String masflg) {
		this.masflg = masflg;
	}

	public String getJoewkb() {
		return joewkb;
	}

	public void setJoewkb(String joewkb) {
		this.joewkb = joewkb;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getTorokuzumi() {
		return torokuzumi;
	}

	public void setTorokuzumi(String torokuzumi) {
		this.torokuzumi = torokuzumi;
	}

	public String getParam() {
		return param;
	}

	public void setParam(String param) {
		this.param = param;
	}

	public String getInitial() {
		return initial;
	}

	public void setInitial(String initial) {
		this.initial = initial;
	}

}
