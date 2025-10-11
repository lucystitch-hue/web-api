package jp.go.test.testapi.bean;

import com.fasterxml.jackson.annotation.JsonTypeName;

@JsonTypeName("oshiuma")
public class OshiUmaJsonBean {
	String bna; // "Horse name"
	String blr; // "Bloodline registration number"
	String sexcod; // "Gender code"
	String age; // "Horse age"
	String delyear; // "Racehorse deletion year"
	String tyn; // "Trainer name"
	String wkb; // "East-West division code"
	String rahmaskbn; // "Racehorse deletion division"
	String shusso; // "Entry"
	String hoboku; // "Pasture"
	String url; // "URL"
	String torokuzumi; // "Favorite horse already registered"

	public String getBna() {
		return bna;
	}

	public void setBna(String bna) {
		this.bna = bna;
	}

	public String getBlr() {
		return blr;
	}

	public void setBlr(String blr) {
		this.blr = blr;
	}

	public String getSexcod() {
		return sexcod;
	}

	public void setSexcod(String sexcod) {
		this.sexcod = sexcod;
	}

	public String getDelyear() {
		return delyear;
	}

	public void setDelyear(String delyear) {
		this.delyear = delyear;
	}

	public String getTyn() {
		return tyn;
	}

	public void setTyn(String tyn) {
		this.tyn = tyn;
	}

	public String getWkb() {
		return wkb;
	}

	public void setWkb(String wkb) {
		this.wkb = wkb;
	}

	public String getRahmaskbn() {
		return rahmaskbn;
	}

	public void setRahmaskbn(String rahmaskbn) {
		this.rahmaskbn = rahmaskbn;
	}

	public String getShusso() {
		return shusso;
	}

	public void setShusso(String shusso) {
		this.shusso = shusso;
	}

	public String getHoboku() {
		return hoboku;
	}

	public void setHoboku(String hoboku) {
		this.hoboku = hoboku;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}

	public String getTorokuzumi() {
		return torokuzumi;
	}

	public void setTorokuzumi(String torokuzumi) {
		this.torokuzumi = torokuzumi;
	}
}
